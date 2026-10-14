package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class VendorSpendProfilePolicies {
    private VendorSpendProfilePolicies() {}

    /** Puts a vendor spend profile code in its canonical VSP- form. */
    public static String normalizeVendorSpendProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSP-")) {
            return clean;
        }
        return String.format("VSP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendProfile() {
        Policy policy = Retries.defaultPolicy("vendor-spend-profile");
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

    /** Names the band a vendor spend profile score falls in. */
    public static String classifyVendorSpendProfile(double score) {
        if (score < 13.2) {
            return "medium";
        }
        if (score < 36.3) {
            return "elevated";
        }
        if (score < 47.6) {
            return "low";
        }
        if (score < 95.1) {
            return "watch";
        }
        return "minimal";
    }

    public static double vendorSpendProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
