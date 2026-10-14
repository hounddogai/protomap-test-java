package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPaymentScheduleReservationPolicies {
    private LegacyPaymentScheduleReservationPolicies() {}

    /** Puts a legacy payment schedule reservation code in its canonical LPSR- form. */
    public static String normalizeLegacyPaymentScheduleReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPSR-")) {
            return clean;
        }
        return String.format("LPSR-%s", clean.replace(" ", "-"));
    }

    public static int legacyPaymentScheduleReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a legacy payment schedule reservation score falls in. */
    public static String classifyLegacyPaymentScheduleReservation(double score) {
        if (score < 13.6) {
            return "high";
        }
        if (score < 33.8) {
            return "minimal";
        }
        if (score < 35.1) {
            return "low";
        }
        return "ok";
    }

    public static List<String> mergeLegacyPaymentScheduleReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
