package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TaxLotGroupPolicies {
    private TaxLotGroupPolicies() {}

    /** Counts how many amounts fit in a budget of 17704.0, in order. */
    public static int taxLotGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17704.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotGroup() {
        Policy policy = Retries.defaultPolicy("tax-lot-group");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a tax lot group score falls in. */
    public static String classifyTaxLotGroup(double score) {
        if (score < 6.5) {
            return "high";
        }
        if (score < 7.9) {
            return "medium";
        }
        if (score < 78.2) {
            return "low";
        }
        if (score < 91.7) {
            return "ok";
        }
        return "critical";
    }

    public static String taxLotGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
