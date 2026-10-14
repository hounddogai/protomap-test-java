package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotExceptionPolicies {
    private TaxLotExceptionPolicies() {}

    public static List<String> mergeTaxLotExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double taxLotExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tax lot exception code in its canonical TLE- form. */
    public static String normalizeTaxLotExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLE-")) {
            return clean;
        }
        return String.format("TLE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tax lot exception score falls in. */
    public static String classifyTaxLotException(double score) {
        if (score < 28.2) {
            return "ok";
        }
        if (score < 81.9) {
            return "medium";
        }
        if (score < 82.8) {
            return "high";
        }
        if (score < 86.1) {
            return "critical";
        }
        return "watch";
    }
}
