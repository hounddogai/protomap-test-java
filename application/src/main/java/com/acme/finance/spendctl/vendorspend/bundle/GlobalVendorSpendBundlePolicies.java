package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class GlobalVendorSpendBundlePolicies {
    private GlobalVendorSpendBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 45266.0, in order. */
    public static int globalVendorSpendBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45266.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String globalVendorSpendBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
