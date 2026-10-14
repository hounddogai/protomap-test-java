package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DistributionSnapshotPolicies {
    private DistributionSnapshotPolicies() {}

    public static String distributionSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a distribution snapshot score falls in. */
    public static String classifyDistributionSnapshot(double score) {
        if (score < 2.1) {
            return "ok";
        }
        if (score < 14.2) {
            return "watch";
        }
        if (score < 47.6) {
            return "critical";
        }
        if (score < 96.4) {
            return "elevated";
        }
        return "low";
    }

    /** Puts a distribution snapshot code in its canonical DS- form. */
    public static String normalizeDistributionSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DS-")) {
            return clean;
        }
        return String.format("DS-%s", clean.replace(" ", "-"));
    }

    public static int distributionSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
