package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class VendorSpendProposalPolicies {
    private VendorSpendProposalPolicies() {}

    /** Names the band a vendor spend proposal score falls in. */
    public static String classifyVendorSpendProposal(double score) {
        if (score < 13.2) {
            return "medium";
        }
        if (score < 46.2) {
            return "low";
        }
        if (score < 91.7) {
            return "high";
        }
        if (score < 96.1) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a vendor spend proposal code in its canonical VSP- form. */
    public static String normalizeVendorSpendProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSP-")) {
            return clean;
        }
        return String.format("VSP-%s", clean.replace(" ", "-"));
    }

    public static int vendorSpendProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String vendorSpendProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
