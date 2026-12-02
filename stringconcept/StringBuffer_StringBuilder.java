package stringconcept;

public class StringBuffer_StringBuilder {


		public static void main(String[] args) {

			// **TODO** Auto-generated method stub

			StringBuffer buffer= new StringBuffer("vishal");
			System.out.println("Original word:"+buffer);
			System.out.println("Reverse word:"+buffer.reverse());

			System.out.println("-----------------");

			StringBuilder builder= new StringBuilder("Anupriya");
			System.out.println("Original word :"+builder);
			builder.append(" "+"murugan");
			System.out.println("Append word:"+builder);

		}

	}


