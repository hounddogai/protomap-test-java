package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class SeasonalSweepThresholdPolicies {
    private SeasonalSweepThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 39018.0, in order. */
    public static int seasonalSweepThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39018.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a seasonal sweep threshold code in its canonical SST- form. */
    public static String normalizeSeasonalSweepThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SST-")) {
            return clean;
        }
        return String.format("SST-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalSweepThreshold() {
        Policy policy = Retries.defaultPolicy("seasonal-sweep-threshold");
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
}
