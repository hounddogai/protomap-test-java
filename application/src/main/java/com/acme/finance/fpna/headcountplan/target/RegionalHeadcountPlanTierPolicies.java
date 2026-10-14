package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalHeadcountPlanTierPolicies {
    private RegionalHeadcountPlanTierPolicies() {}

    /** Puts a regional headcount plan tier code in its canonical RHPT- form. */
    public static String normalizeRegionalHeadcountPlanTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RHPT-")) {
            return clean;
        }
        return String.format("RHPT-%s", clean.replace(" ", "-"));
    }

    public static String regionalHeadcountPlanTierBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int regionalHeadcountPlanTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
