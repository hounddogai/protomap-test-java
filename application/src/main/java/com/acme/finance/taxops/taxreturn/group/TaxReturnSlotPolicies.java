package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TaxReturnSlotPolicies {
    private TaxReturnSlotPolicies() {}

    public static double taxReturnSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tax return slot score falls in. */
    public static String classifyTaxReturnSlot(double score) {
        if (score < 9.5) {
            return "medium";
        }
        if (score < 28.6) {
            return "watch";
        }
        return "minimal";
    }

    public static String taxReturnSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnSlot() {
        Policy policy = Retries.defaultPolicy("tax-return-slot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
