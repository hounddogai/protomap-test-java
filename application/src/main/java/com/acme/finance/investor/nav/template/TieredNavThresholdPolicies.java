package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TieredNavThresholdPolicies {
    private TieredNavThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 96854.0, in order. */
    public static int tieredNavThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96854.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a tiered nav threshold code in its canonical TNT- form. */
    public static String normalizeTieredNavThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TNT-")) {
            return clean;
        }
        return String.format("TNT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tiered nav threshold score falls in. */
    public static String classifyTieredNavThreshold(double score) {
        if (score < 28.4) {
            return "low";
        }
        if (score < 59.5) {
            return "watch";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredNavThreshold() {
        Policy policy = Retries.defaultPolicy("tiered-nav-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
