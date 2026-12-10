package implementation;

import java.util.Comparator;
import java.util.TreeSet;

public class BinarySearchTree<K, V> {
	
	private class Node {
		private K key;
		private V value;
		private Node left, right;

		private Node(K key, V value) {
			this.key = key;
			this.value = value;
		}
	}

	private Node root;
	private int treeSize, maxEntries;
	private Comparator<K> comparator;

	public BinarySearchTree(Comparator<K> comparator,int maxEntries) {

		if(maxEntries<1||comparator==null) {
			throw new IllegalArgumentException();
		}
		
		this.comparator=comparator;
		this.maxEntries=maxEntries;
		treeSize=0;
		root=null;
	}

	public BinarySearchTree<K, V> add(K key, V value) throws TreeIsFullException {
		
		Node temp=new Node(key,value);

		if(root==null) {
			root=temp;
			treeSize++;
		}
		else {
			search(root,temp);
		}
		return this;
		
	}

	private void search(Node r,Node t) throws TreeIsFullException {
		int compare=comparator.compare(r.key, t.key);

		if(compare>0) {
			if(r.left!=null) {
				search(r.left,t);
				return;
			}

			if(isFull()) {
				throw new TreeIsFullException("");
			}
			r.left=t;
			treeSize++;
		}

		else if(compare<0) {
			if(r.right!=null) {
				search(r.right,t);
				return;
			}

			if(isFull()) {
				throw new TreeIsFullException("");
			}
			r.right=t;
			treeSize++;
		}

		else {
			r.value=t.value;
		}

	}

	public String toString() {
		String temp=inOrder(root);

		if(temp.equals("")) {
			return "EMPTY TREE";
		}
		return temp;
	}

	private String inOrder(Node r) {
		if(r==null) {
			return "";
		}
		return inOrder(r.left)+"{"+r.key+":"+r.value+"}"+inOrder(r.right);
	}

	public boolean isEmpty() {
		return root == null;
	}

	public int size() {
		return treeSize;
	}

	public boolean isFull() {
		return treeSize == maxEntries;
	}

	public KeyValuePair<K, V> getMinimumKeyValue() throws TreeIsEmptyException {
		if(isEmpty()) {
			throw new TreeIsEmptyException("");
		}
		Node temp=minNode(root);
		return new KeyValuePair<K, V>(temp.key,temp.value);
	}

	private Node minNode(Node r) {

		if(r.left!=null) {
			return minNode(r.left);
		}
		return r;
	}

	public KeyValuePair<K, V> getMaximumKeyValue() throws TreeIsEmptyException {
		if(isEmpty()) {
			throw new TreeIsEmptyException("");
		}
		Node temp=maxNode(root);
		return new KeyValuePair<K, V>(temp.key,temp.value);
	}

	private Node maxNode(Node r) {
		if(r.right!=null) {
			return maxNode(r.right);
		}
		return r;
	}

	public KeyValuePair<K, V> find(K key) {
		if(isEmpty()) {
			return null;
		}
		Node temp=findNode(root,key);
		if(temp==null) {
			return null;
		}
		return new KeyValuePair<K, V>(temp.key,temp.value);
	}

	private Node findNode(Node r,K key) {
		int compare=comparator.compare(r.key, key);

		if(compare>0) {
			if(r.left!=null) {
				return findNode(r.left,key);
			}
			return null;
		}

		else if(compare<0) {
			if(r.right!=null) {
				return findNode(r.right,key);
			}
			return null;
		}
		return r;
	}

	public BinarySearchTree<K, V> delete(K key) throws TreeIsEmptyException {

		if(isEmpty()) {
			throw new TreeIsEmptyException("");
		}
		
		if(key==null) {
			throw new IllegalArgumentException();
		}

		Node deleteP=findParent(root,key);

		if(deleteP==null) {
			return this;
		}
		
		boolean isRight=true;
		Node deleteT=deleteP.right;

		if(comparator.compare(root.key, key)==0) {
			deleteT=root;
		}

		else if(deleteP.left!=null&&comparator.compare(deleteP.left.key, key)==0) {
			deleteT=deleteP.left;
			isRight=false;
		}

		if(deleteT.left==null&&deleteT.right==null) {

			if(deleteT==root) {
				root=null;
			}
			else if(isRight) {
				deleteP.right=null;
			}
			else{
				deleteP.left=null;
			}
		}

		else {

			deleteP=deleteT.right;

			if(deleteT.left!=null) {
				deleteP=deleteT.left;
			}

			if(deleteT.left!=null&&deleteT.right!=null) {

				if(deleteT.left.right!=null) {
					deleteP=deleteHelper(deleteT.left);
				}

				else {
					deleteT.left=deleteP.left;
				}	
			}

			else {
				deleteT.right=deleteP.right;
				deleteT.left=deleteP.left;
			}

			deleteT.key=deleteP.key;
			deleteT.value=deleteP.value;
		}
		
		treeSize--;
		return this;
		
	}

	private Node deleteHelper(Node r) {
		if(r.right.right!=null) {
			return deleteHelper(r.right);
		}
		Node toReturn=r.right;
		r.right=r.right.left;
		return toReturn;
	}

	private Node findParent(Node r,K key) {
		
		if(r==null) {
			return null;
		}
		
		int compare=comparator.compare(r.key, key);

		if(compare>0) {
			
			if(r.left!=null&&comparator.compare(r.left.key, key)==0) {
				return r;
			}
			return findParent(r.left,key);
		}

		if(compare<0) {
			if(r.right!=null&&comparator.compare(r.right.key, key)==0) {
				return r;
			}
			return findParent(r.right,key);
		}

		return r;
	}

	public void processInorder(Callback<K, V> callback) {
		if(callback==null) {
			throw new IllegalArgumentException();
		}
		inOrderCallBack(root,callback);
	}

	private void inOrderCallBack(Node r,Callback<K, V> callback) {
		if(r==null) {
			return;
		}
		inOrderCallBack(r.left,callback);
		callback.process(r.key, r.value);
		inOrderCallBack(r.right,callback);
	}

	public BinarySearchTree<K, V> subTree(K lowerLimit, K upperLimit) {
			BinarySearchTree<K,V>temp= new BinarySearchTree<K, V>(comparator,maxEntries);
			subTree(temp,root,lowerLimit,upperLimit);
			return temp;
			
	}

	private void subTree(BinarySearchTree<K,V> temp,Node r,K lowerLimit, K upperLimit) {
		
		if(r==null) {
			return;
		}

		int lowLim=comparator.compare(lowerLimit, r.key);
		int upLim=comparator.compare(upperLimit, r.key);

		if(lowLim<=0&&upLim>=0) {
			try {
				temp.add(r.key, r.value);
			} catch (TreeIsFullException e) {

			}
		}

		if(lowLim<=0) {
			subTree(temp,r.left,lowerLimit,upperLimit);
			
		}

		if(upLim>=0) {
			subTree(temp,r.right,lowerLimit,upperLimit);
		}

	}

	public TreeSet<V> getLeavesValues() {
		TreeSet<V>temp= new TreeSet<V>();
		leavesHelper(temp,root);
		return temp;

	}

	private void leavesHelper(TreeSet<V>temp,Node r) {
		if(r==null) {
			return;
		}
		leavesHelper(temp,r.left);
		if(r.left==null&&r.right==null) {
			temp.add(r.value);
		}
		leavesHelper(temp,r.right);

	}
	
}
