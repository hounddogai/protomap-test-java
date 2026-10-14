package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingStandalonePriceTierPolicies {
    private PendingStandalonePriceTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingStandalonePriceTier() {
        Policy policy = Retries.defaultPolicy("pending-standalone-price-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a pending standalone price tier score falls in. */
    public static String classifyPendingStandalonePriceTier(double score) {
        if (score < 38.6) {
            return "high";
        }
        if (score < 52.6) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a pending standalone price tier code in its canonical PSPT- form. */
    public static String normalizePendingStandalonePriceTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSPT-")) {
            return clean;
        }
        return String.format("PSPT-%s", clean.replace(" ", "-"));
    }

    public static double pendingStandalonePriceTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
