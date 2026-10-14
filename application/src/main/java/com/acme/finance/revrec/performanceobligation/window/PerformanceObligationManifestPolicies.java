package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationManifestPolicies {
    private PerformanceObligationManifestPolicies() {}

    /** Puts a performance obligation manifest code in its canonical POM- form. */
    public static String normalizePerformanceObligationManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POM-")) {
            return clean;
        }
        return String.format("POM-%s", clean.replace(" ", "-"));
    }

    public static String performanceObligationManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergePerformanceObligationManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double performanceObligationManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
