package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationExceptionPolicies {
    private PerformanceObligationExceptionPolicies() {}

    public static List<String> mergePerformanceObligationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a performance obligation exception code in its canonical POE- form. */
    public static String normalizePerformanceObligationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POE-")) {
            return clean;
        }
        return String.format("POE-%s", clean.replace(" ", "-"));
    }

    public static String performanceObligationExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double performanceObligationExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.43;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
