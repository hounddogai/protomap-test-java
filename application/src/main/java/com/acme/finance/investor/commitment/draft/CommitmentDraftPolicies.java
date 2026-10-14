package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CommitmentDraftPolicies {
    private CommitmentDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 12770.0, in order. */
    public static int commitmentDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12770.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a commitment draft code in its canonical CD- form. */
    public static String normalizeCommitmentDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CD-")) {
            return clean;
        }
        return String.format("CD-%s", clean.replace(" ", "-"));
    }

    public static String commitmentDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int commitmentDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
