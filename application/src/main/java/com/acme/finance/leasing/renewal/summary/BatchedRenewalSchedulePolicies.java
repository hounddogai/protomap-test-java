package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedRenewalSchedulePolicies {
    private BatchedRenewalSchedulePolicies() {}

    /** Puts a batched renewal schedule code in its canonical BRS- form. */
    public static String normalizeBatchedRenewalScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BRS-")) {
            return clean;
        }
        return String.format("BRS-%s", clean.replace(" ", "-"));
    }

    public static double batchedRenewalScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
