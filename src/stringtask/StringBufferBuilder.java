package stringtask;


		public class StringBufferBuilder {
		    public static void main(String[] args) {

		        // 1. StringBuffer - Reverse pannuradhu
		        StringBuffer sb = new StringBuffer("Hello");
		        System.out.println("Original Word: " + sb);
		        sb.reverse();
		        System.out.println("StringBuffer Reverse: " + sb); // olleH

		        // 2. StringBuilder - Append pannuradhu (sera vaikkuradhu)
		        StringBuilder sbd = new StringBuilder("Hello");
		        sbd.append(" World");
		        System.out.println("StringBuilder Append: " + sbd); // Hello World

		        // Extra: StringBuilder la yum reverse panna mudiyum
		        StringBuilder sbd2 = new StringBuilder("Java");
		        System.out.println("StringBuilder Reverse: " + sbd2.reverse()); // avaJ
		    }
		}

