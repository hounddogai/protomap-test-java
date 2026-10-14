package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WeightedPurchaseCardBundlePolicies {
    private WeightedPurchaseCardBundlePolicies() {}

    /** Puts a weighted purchase card bundle code in its canonical WPCB- form. */
    public static String normalizeWeightedPurchaseCardBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPCB-")) {
            return clean;
        }
        return String.format("WPCB-%s", clean.replace(" ", "-"));
    }

    public static double weightedPurchaseCardBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedPurchaseCardBundle() {
        Policy policy = Retries.defaultPolicy("weighted-purchase-card-bundle");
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
