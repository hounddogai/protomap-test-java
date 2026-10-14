package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CommitmentEntryPolicies {
    private CommitmentEntryPolicies() {}

    public static String commitmentEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a commitment entry code in its canonical CE- form. */
    public static String normalizeCommitmentEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CE-")) {
            return clean;
        }
        return String.format("CE-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 27839.0, in order. */
    public static int commitmentEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27839.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
