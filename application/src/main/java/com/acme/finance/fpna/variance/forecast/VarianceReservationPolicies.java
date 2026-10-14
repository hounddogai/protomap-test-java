package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceReservationPolicies {
    private VarianceReservationPolicies() {}

    /** Puts a variance reservation code in its canonical VR- form. */
    public static String normalizeVarianceReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VR-")) {
            return clean;
        }
        return String.format("VR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a variance reservation score falls in. */
    public static String classifyVarianceReservation(double score) {
        if (score < 2.7) {
            return "high";
        }
        if (score < 43.1) {
            return "low";
        }
        if (score < 81.1) {
            return "elevated";
        }
        if (score < 98.9) {
            return "critical";
        }
        return "minimal";
    }

    public static List<String> mergeVarianceReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
