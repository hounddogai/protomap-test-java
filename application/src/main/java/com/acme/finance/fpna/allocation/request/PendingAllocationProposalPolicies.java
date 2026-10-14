package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingAllocationProposalPolicies {
    private PendingAllocationProposalPolicies() {}

    /** Puts a pending allocation proposal code in its canonical PAP- form. */
    public static String normalizePendingAllocationProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PAP-")) {
            return clean;
        }
        return String.format("PAP-%s", clean.replace(" ", "-"));
    }

    public static String pendingAllocationProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
