package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedBankStatementDigestPolicies {
    private CappedBankStatementDigestPolicies() {}

    public static double cappedBankStatementDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int cappedBankStatementDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a capped bank statement digest score falls in. */
    public static String classifyCappedBankStatementDigest(double score) {
        if (score < 28.6) {
            return "medium";
        }
        if (score < 77.2) {
            return "high";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 54805.0, in order. */
    public static int cappedBankStatementDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54805.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
