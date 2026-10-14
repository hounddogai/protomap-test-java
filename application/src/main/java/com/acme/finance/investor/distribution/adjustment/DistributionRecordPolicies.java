package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionRecordPolicies {
    private DistributionRecordPolicies() {}

    /** Puts a distribution record code in its canonical DR- form. */
    public static String normalizeDistributionRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DR-")) {
            return clean;
        }
        return String.format("DR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a distribution record score falls in. */
    public static String classifyDistributionRecord(double score) {
        if (score < 8.6) {
            return "low";
        }
        if (score < 27.5) {
            return "elevated";
        }
        return "medium";
    }

    public static List<String> mergeDistributionRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
