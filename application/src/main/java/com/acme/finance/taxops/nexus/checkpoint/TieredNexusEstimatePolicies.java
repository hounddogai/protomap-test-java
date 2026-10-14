package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredNexusEstimatePolicies {
    private TieredNexusEstimatePolicies() {}

    public static double tieredNexusEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tiered nexus estimate code in its canonical TNE- form. */
    public static String normalizeTieredNexusEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TNE-")) {
            return clean;
        }
        return String.format("TNE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTieredNexusEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
