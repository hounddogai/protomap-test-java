package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictProvisionSummaryPolicies {
    private StrictProvisionSummaryPolicies() {}

    public static List<String> mergeStrictProvisionSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double strictProvisionSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a strict provision summary code in its canonical SPS- form. */
    public static String normalizeStrictProvisionSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPS-")) {
            return clean;
        }
        return String.format("SPS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict provision summary score falls in. */
    public static String classifyStrictProvisionSummary(double score) {
        if (score < 19.7) {
            return "ok";
        }
        if (score < 49.4) {
            return "medium";
        }
        if (score < 58.2) {
            return "critical";
        }
        if (score < 89.2) {
            return "elevated";
        }
        return "watch";
    }
}
