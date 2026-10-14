package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ContractAdjustmentPolicies {
    private ContractAdjustmentPolicies() {}

    public static int contractAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String contractAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a contract adjustment code in its canonical CA- form. */
    public static String normalizeContractAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 6415.0, in order. */
    public static int contractAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6415.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
