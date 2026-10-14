package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingReservationPolicies {
    private WithholdingReservationPolicies() {}

    /** Names the band a withholding reservation score falls in. */
    public static String classifyWithholdingReservation(double score) {
        if (score < 10.7) {
            return "low";
        }
        if (score < 36.9) {
            return "watch";
        }
        if (score < 51.7) {
            return "critical";
        }
        return "ok";
    }

    /** Puts a withholding reservation code in its canonical WR- form. */
    public static String normalizeWithholdingReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WR-")) {
            return clean;
        }
        return String.format("WR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeWithholdingReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
