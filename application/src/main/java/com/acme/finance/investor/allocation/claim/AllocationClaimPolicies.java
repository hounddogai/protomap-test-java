package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AllocationClaimPolicies {
    private AllocationClaimPolicies() {}

    /** Puts a allocation claim code in its canonical AC- form. */
    public static String normalizeAllocationClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AC-")) {
            return clean;
        }
        return String.format("AC-%s", clean.replace(" ", "-"));
    }

    public static double allocationClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
