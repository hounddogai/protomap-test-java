package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class VendorSpendVariancePolicies {
    private VendorSpendVariancePolicies() {}

    /** Names the band a vendor spend variance score falls in. */
    public static String classifyVendorSpendVariance(double score) {
        if (score < 1.1) {
            return "high";
        }
        if (score < 75.0) {
            return "medium";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendVariance() {
        Policy policy = Retries.defaultPolicy("vendor-spend-variance");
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

    /** Puts a vendor spend variance code in its canonical VSV- form. */
    public static String normalizeVendorSpendVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSV-")) {
            return clean;
        }
        return String.format("VSV-%s", clean.replace(" ", "-"));
    }

    public static double vendorSpendVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
