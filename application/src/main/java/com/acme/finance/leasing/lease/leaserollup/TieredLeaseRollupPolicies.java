package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredLeaseRollupPolicies {
    private TieredLeaseRollupPolicies() {}

    public static double tieredLeaseRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tiered lease rollup code in its canonical TLR- form. */
    public static String normalizeTieredLeaseRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLR-")) {
            return clean;
        }
        return String.format("TLR-%s", clean.replace(" ", "-"));
    }
}
