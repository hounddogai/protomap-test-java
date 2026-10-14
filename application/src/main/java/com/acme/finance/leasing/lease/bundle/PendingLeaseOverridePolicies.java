package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingLeaseOverridePolicies {
    private PendingLeaseOverridePolicies() {}

    public static String pendingLeaseOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a pending lease override code in its canonical PLO- form. */
    public static String normalizePendingLeaseOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PLO-")) {
            return clean;
        }
        return String.format("PLO-%s", clean.replace(" ", "-"));
    }
}
