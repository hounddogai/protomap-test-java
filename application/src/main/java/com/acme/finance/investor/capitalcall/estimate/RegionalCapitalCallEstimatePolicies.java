package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalCapitalCallEstimatePolicies {
    private RegionalCapitalCallEstimatePolicies() {}

    public static String regionalCapitalCallEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 72194.0, in order. */
    public static int regionalCapitalCallEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72194.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
