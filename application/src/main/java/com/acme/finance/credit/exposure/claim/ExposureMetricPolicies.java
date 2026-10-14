package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureMetricPolicies {
    private ExposureMetricPolicies() {}

    /** Puts a exposure metric code in its canonical EM- form. */
    public static String normalizeExposureMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EM-")) {
            return clean;
        }
        return String.format("EM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeExposureMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double exposureMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
