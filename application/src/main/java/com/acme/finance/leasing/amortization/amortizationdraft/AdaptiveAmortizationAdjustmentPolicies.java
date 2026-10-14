package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveAmortizationAdjustmentPolicies {
    private AdaptiveAmortizationAdjustmentPolicies() {}

    /** Names the band a adaptive amortization adjustment score falls in. */
    public static String classifyAdaptiveAmortizationAdjustment(double score) {
        if (score < 10.7) {
            return "medium";
        }
        if (score < 61.9) {
            return "high";
        }
        if (score < 76.1) {
            return "elevated";
        }
        return "low";
    }

    /** Puts a adaptive amortization adjustment code in its canonical AAA- form. */
    public static String normalizeAdaptiveAmortizationAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AAA-")) {
            return clean;
        }
        return String.format("AAA-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveAmortizationAdjustment() {
        Policy policy = Retries.defaultPolicy("adaptive-amortization-adjustment");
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

    public static String adaptiveAmortizationAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
