package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitDigestPolicies {
    private SpendLimitDigestPolicies() {}

    public static int spendLimitDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a spend limit digest score falls in. */
    public static String classifySpendLimitDigest(double score) {
        if (score < 13.9) {
            return "medium";
        }
        if (score < 50.1) {
            return "elevated";
        }
        if (score < 77.7) {
            return "high";
        }
        if (score < 80.1) {
            return "critical";
        }
        return "ok";
    }

    public static List<String> mergeSpendLimitDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a spend limit digest code in its canonical SLD- form. */
    public static String normalizeSpendLimitDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLD-")) {
            return clean;
        }
        return String.format("SLD-%s", clean.replace(" ", "-"));
    }
}
