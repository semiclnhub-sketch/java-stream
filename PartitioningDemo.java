public class PartitioningDemo {

    public static void main(String[] args) {
        List<Integer> numberList = Arrays.asList(2, 3, 4, 5, 6, 8, 9);

        Map<Boolean, List<Integer>> partitionedMap =
                numberList.stream()
                        .collect(Collectors.partitioningBy(num -> num % 2 == 0));

        System.out.println("Even numbers : " + partitionedMap.get(true));
        System.out.println("Odd numbers : " + partitionedMap.get(false));
    }
}
