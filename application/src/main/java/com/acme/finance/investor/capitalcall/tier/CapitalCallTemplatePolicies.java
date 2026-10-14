package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CapitalCallTemplatePolicies {
    private CapitalCallTemplatePolicies() {}

    /** Names the band a capital call template score falls in. */
    public static String classifyCapitalCallTemplate(double score) {
        if (score < 3.0) {
            return "elevated";
        }
        if (score < 20.6) {
            return "watch";
        }
        if (score < 64.1) {
            return "ok";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCapitalCallTemplate() {
        Policy policy = Retries.defaultPolicy("capital-call-template");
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

    public static double capitalCallTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
