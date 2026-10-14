package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureTargetPolicies {
    private ExposureTargetPolicies() {}

    /** Names the band a exposure target score falls in. */
    public static String classifyExposureTarget(double score) {
        if (score < 46.1) {
            return "low";
        }
        if (score < 50.2) {
            return "ok";
        }
        if (score < 58.1) {
            return "elevated";
        }
        if (score < 95.9) {
            return "watch";
        }
        return "high";
    }

    /** Puts a exposure target code in its canonical ET- form. */
    public static String normalizeExposureTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ET-")) {
            return clean;
        }
        return String.format("ET-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeExposureTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 99298.0, in order. */
    public static int exposureTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99298.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
