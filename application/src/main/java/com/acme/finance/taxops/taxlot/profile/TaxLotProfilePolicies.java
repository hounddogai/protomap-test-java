package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TaxLotProfilePolicies {
    private TaxLotProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotProfile() {
        Policy policy = Retries.defaultPolicy("tax-lot-profile");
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

    public static String taxLotProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a tax lot profile score falls in. */
    public static String classifyTaxLotProfile(double score) {
        if (score < 43.1) {
            return "medium";
        }
        if (score < 48.6) {
            return "high";
        }
        if (score < 62.2) {
            return "minimal";
        }
        if (score < 98.0) {
            return "elevated";
        }
        return "watch";
    }
}
