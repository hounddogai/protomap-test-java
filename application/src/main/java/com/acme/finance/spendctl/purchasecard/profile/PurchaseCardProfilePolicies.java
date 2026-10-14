package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PurchaseCardProfilePolicies {
    private PurchaseCardProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePurchaseCardProfile() {
        Policy policy = Retries.defaultPolicy("purchase-card-profile");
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

    /** Puts a purchase card profile code in its canonical PCP- form. */
    public static String normalizePurchaseCardProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCP-")) {
            return clean;
        }
        return String.format("PCP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a purchase card profile score falls in. */
    public static String classifyPurchaseCardProfile(double score) {
        if (score < 46.7) {
            return "critical";
        }
        if (score < 91.7) {
            return "elevated";
        }
        return "medium";
    }

    public static double purchaseCardProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
