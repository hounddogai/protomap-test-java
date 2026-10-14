package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CommitmentTierPolicies {
    private CommitmentTierPolicies() {}

    public static String commitmentTierBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a commitment tier code in its canonical CT- form. */
    public static String normalizeCommitmentTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CT-")) {
            return clean;
        }
        return String.format("CT-%s", clean.replace(" ", "-"));
    }
}
