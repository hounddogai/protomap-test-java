package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalCapitalCallCyclePolicies {
    private RegionalCapitalCallCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 79974.0, in order. */
    public static int regionalCapitalCallCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79974.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String regionalCapitalCallCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
