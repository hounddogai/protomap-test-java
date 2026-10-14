package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedProvisionTierPolicies {
    private WeightedProvisionTierPolicies() {}

    /** Puts a weighted provision tier code in its canonical WPT- form. */
    public static String normalizeWeightedProvisionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPT-")) {
            return clean;
        }
        return String.format("WPT-%s", clean.replace(" ", "-"));
    }

    public static double weightedProvisionTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedProvisionTier() {
        Policy policy = Retries.defaultPolicy("weighted-provision-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
