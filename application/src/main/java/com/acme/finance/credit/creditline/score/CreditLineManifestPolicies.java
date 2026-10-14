package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CreditLineManifestPolicies {
    private CreditLineManifestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineManifest() {
        Policy policy = Retries.defaultPolicy("credit-line-manifest");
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

    public static double creditLineManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.67;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 61395.0, in order. */
    public static int creditLineManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61395.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a credit line manifest score falls in. */
    public static String classifyCreditLineManifest(double score) {
        if (score < 64.9) {
            return "elevated";
        }
        if (score < 87.2) {
            return "watch";
        }
        if (score < 88.1) {
            return "minimal";
        }
        return "low";
    }
}
