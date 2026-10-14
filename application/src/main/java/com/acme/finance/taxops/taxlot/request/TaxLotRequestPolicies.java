package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotRequestPolicies {
    private TaxLotRequestPolicies() {}

    public static double taxLotRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.67;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tax lot request score falls in. */
    public static String classifyTaxLotRequest(double score) {
        if (score < 7.0) {
            return "watch";
        }
        if (score < 55.4) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeTaxLotRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a tax lot request code in its canonical TLR- form. */
    public static String normalizeTaxLotRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLR-")) {
            return clean;
        }
        return String.format("TLR-%s", clean.replace(" ", "-"));
    }
}
