package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalVendorSpendLedgerPolicies {
    private RegionalVendorSpendLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 42165.0, in order. */
    public static int regionalVendorSpendLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42165.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double regionalVendorSpendLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeRegionalVendorSpendLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int regionalVendorSpendLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
