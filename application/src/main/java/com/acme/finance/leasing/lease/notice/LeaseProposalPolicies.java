package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LeaseProposalPolicies {
    private LeaseProposalPolicies() {}

    public static double leaseProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a lease proposal code in its canonical LP- form. */
    public static String normalizeLeaseProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LP-")) {
            return clean;
        }
        return String.format("LP-%s", clean.replace(" ", "-"));
    }
}
