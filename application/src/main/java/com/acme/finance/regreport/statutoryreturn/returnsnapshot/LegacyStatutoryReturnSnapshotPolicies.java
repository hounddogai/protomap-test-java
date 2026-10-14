package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LegacyStatutoryReturnSnapshotPolicies {
    private LegacyStatutoryReturnSnapshotPolicies() {}

    public static int legacyStatutoryReturnSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String legacyStatutoryReturnSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a legacy statutory return snapshot score falls in. */
    public static String classifyLegacyStatutoryReturnSnapshot(double score) {
        if (score < 76.6) {
            return "minimal";
        }
        if (score < 81.6) {
            return "watch";
        }
        return "elevated";
    }

    /** Puts a legacy statutory return snapshot code in its canonical LSRS- form. */
    public static String normalizeLegacyStatutoryReturnSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSRS-")) {
            return clean;
        }
        return String.format("LSRS-%s", clean.replace(" ", "-"));
    }
}
