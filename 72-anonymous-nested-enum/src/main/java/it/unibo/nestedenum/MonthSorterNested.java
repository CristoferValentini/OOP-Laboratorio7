package it.unibo.nestedenum;

import java.util.Comparator;

/**
 * Implementation of {@link MonthSorter}.
 */
public final class MonthSorterNested implements MonthSorter {

    private boolean isEquals(String string, Month month) {
        return month.name().toLowerCase().startsWith(string.toLowerCase());
    }

    @Override
    public Comparator<String> sortByDays() {
        return new SortByDays();
    }

    @Override
    public Comparator<String> sortByOrder() {
        return new SortByMonthOrder();
    }

    public enum Month {
        JANUARY(31),
        FEBRUARY(28),
        MARCH(31),
        APRIL(30),
        MAY(31),
        JUNE(30),
        JULY(31),
        AUGUST(31),
        SEPTEMBER(30),
        OCTOBER(31),
        NOVEMBER(30),
        DECEMBER(31);

        private final int days;

        Month(int days) {
            this.days = days;
        }

        public int getDays() {
            return this.days;
        }

        public static Month fromString(String string) {
            int matching = 0;
            int index = -1;
            MonthSorterNested sorter = new MonthSorterNested();
            for (Month element : values()) {
                if (sorter.isEquals(string, element)) {
                    matching++;
                    index = element.ordinal();
                }
            }
            if (matching == 1) {
                return Month.values()[index];
            }
            throw new IllegalArgumentException();
        }

    }

    public class SortByMonthOrder implements Comparator<String> {

        @Override
        public int compare(String firstString, String secondString) {
            return (Month.fromString(firstString).compareTo(Month.fromString(secondString)));
        }

    }

    public class SortByDays implements Comparator<String> {
        @Override
        public int compare(String firstString, String secondString) {
            return Month.fromString(firstString).getDays() - (Month.fromString(secondString)).getDays();
        }
    }
}
