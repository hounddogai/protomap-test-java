package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class BatchedAccrualRulePolicies {
    private BatchedAccrualRulePolicies() {}

    public static String batchedAccrualRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int batchedAccrualRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a batched accrual rule code in its canonical BAR- form. */
    public static String normalizeBatchedAccrualRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BAR-")) {
            return clean;
        }
        return String.format("BAR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 48316.0, in order. */
    public static int batchedAccrualRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48316.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
