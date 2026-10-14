package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictLimitBreachAgreementPolicies {
    private StrictLimitBreachAgreementPolicies() {}

    /** Counts how many amounts fit in a budget of 75376.0, in order. */
    public static int strictLimitBreachAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75376.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String strictLimitBreachAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a strict limit breach agreement score falls in. */
    public static String classifyStrictLimitBreachAgreement(double score) {
        if (score < 22.8) {
            return "medium";
        }
        if (score < 76.0) {
            return "watch";
        }
        return "critical";
    }

    public static int strictLimitBreachAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
