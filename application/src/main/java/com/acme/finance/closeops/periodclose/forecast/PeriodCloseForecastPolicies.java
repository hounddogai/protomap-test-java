package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseForecastPolicies {
    private PeriodCloseForecastPolicies() {}

    public static List<String> mergePeriodCloseForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a period close forecast code in its canonical PCF- form. */
    public static String normalizePeriodCloseForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCF-")) {
            return clean;
        }
        return String.format("PCF-%s", clean.replace(" ", "-"));
    }
}
