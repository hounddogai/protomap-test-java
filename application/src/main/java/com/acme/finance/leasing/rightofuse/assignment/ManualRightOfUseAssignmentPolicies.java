package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualRightOfUseAssignmentPolicies {
    private ManualRightOfUseAssignmentPolicies() {}

    public static String manualRightOfUseAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a manual right of use assignment code in its canonical MROUA- form. */
    public static String normalizeManualRightOfUseAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MROUA-")) {
            return clean;
        }
        return String.format("MROUA-%s", clean.replace(" ", "-"));
    }

    public static int manualRightOfUseAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a manual right of use assignment score falls in. */
    public static String classifyManualRightOfUseAssignment(double score) {
        if (score < 29.5) {
            return "watch";
        }
        if (score < 84.8) {
            return "medium";
        }
        return "high";
    }
}
