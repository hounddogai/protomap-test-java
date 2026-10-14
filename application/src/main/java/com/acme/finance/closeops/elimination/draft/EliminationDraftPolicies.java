package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class EliminationDraftPolicies {
    private EliminationDraftPolicies() {}

    /** Names the band a elimination draft score falls in. */
    public static String classifyEliminationDraft(double score) {
        if (score < 2.1) {
            return "watch";
        }
        if (score < 47.6) {
            return "low";
        }
        if (score < 62.7) {
            return "ok";
        }
        return "high";
    }

    public static String eliminationDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 10400.0, in order. */
    public static int eliminationDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10400.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a elimination draft code in its canonical ED- form. */
    public static String normalizeEliminationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ED-")) {
            return clean;
        }
        return String.format("ED-%s", clean.replace(" ", "-"));
    }
}
