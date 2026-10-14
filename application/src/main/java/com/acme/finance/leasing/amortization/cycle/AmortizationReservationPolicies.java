package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationReservationPolicies {
    private AmortizationReservationPolicies() {}

    public static List<String> mergeAmortizationReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a amortization reservation code in its canonical AR- form. */
    public static String normalizeAmortizationReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AR-")) {
            return clean;
        }
        return String.format("AR-%s", clean.replace(" ", "-"));
    }

    public static int amortizationReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a amortization reservation score falls in. */
    public static String classifyAmortizationReservation(double score) {
        if (score < 33.1) {
            return "high";
        }
        if (score < 35.8) {
            return "minimal";
        }
        if (score < 93.9) {
            return "low";
        }
        return "critical";
    }
}
