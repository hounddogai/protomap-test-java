package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureForecastPolicies {
    private ExposureForecastPolicies() {}

    public static int exposureForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a exposure forecast code in its canonical EF- form. */
    public static String normalizeExposureForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EF-")) {
            return clean;
        }
        return String.format("EF-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeExposureForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
