package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledHeadcountPlanOverridePolicies {
    private ScheduledHeadcountPlanOverridePolicies() {}

    /** Puts a scheduled headcount plan override code in its canonical SHPO- form. */
    public static String normalizeScheduledHeadcountPlanOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SHPO-")) {
            return clean;
        }
        return String.format("SHPO-%s", clean.replace(" ", "-"));
    }

    public static String scheduledHeadcountPlanOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
