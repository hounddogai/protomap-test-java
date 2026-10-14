package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class StrictStatutoryReturnThresholdPolicies {
    private StrictStatutoryReturnThresholdPolicies() {}

    public static int strictStatutoryReturnThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a strict statutory return threshold code in its canonical SSRT- form. */
    public static String normalizeStrictStatutoryReturnThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSRT-")) {
            return clean;
        }
        return String.format("SSRT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 63329.0, in order. */
    public static int strictStatutoryReturnThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63329.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictStatutoryReturnThreshold() {
        Policy policy = Retries.defaultPolicy("strict-statutory-return-threshold");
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
