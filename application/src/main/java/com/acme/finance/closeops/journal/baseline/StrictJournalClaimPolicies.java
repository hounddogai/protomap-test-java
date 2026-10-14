package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictJournalClaimPolicies {
    private StrictJournalClaimPolicies() {}

    public static String strictJournalClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 76879.0, in order. */
    public static int strictJournalClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76879.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict journal claim score falls in. */
    public static String classifyStrictJournalClaim(double score) {
        if (score < 9.2) {
            return "watch";
        }
        if (score < 32.4) {
            return "ok";
        }
        if (score < 57.9) {
            return "elevated";
        }
        return "low";
    }
}
