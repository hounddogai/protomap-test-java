package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedNavGroupPolicies {
    private CappedNavGroupPolicies() {}

    public static List<String> mergeCappedNavGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double cappedNavGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a capped nav group code in its canonical CNG- form. */
    public static String normalizeCappedNavGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CNG-")) {
            return clean;
        }
        return String.format("CNG-%s", clean.replace(" ", "-"));
    }

    /** Names the band a capped nav group score falls in. */
    public static String classifyCappedNavGroup(double score) {
        if (score < 67.2) {
            return "high";
        }
        if (score < 79.9) {
            return "medium";
        }
        return "elevated";
    }
}
