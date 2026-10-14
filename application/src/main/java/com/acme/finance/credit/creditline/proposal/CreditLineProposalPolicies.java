package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CreditLineProposalPolicies {
    private CreditLineProposalPolicies() {}

    public static double creditLineProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int creditLineProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a credit line proposal score falls in. */
    public static String classifyCreditLineProposal(double score) {
        if (score < 87.1) {
            return "watch";
        }
        if (score < 90.7) {
            return "minimal";
        }
        return "ok";
    }

    /** Puts a credit line proposal code in its canonical CLP- form. */
    public static String normalizeCreditLineProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLP-")) {
            return clean;
        }
        return String.format("CLP-%s", clean.replace(" ", "-"));
    }
}
