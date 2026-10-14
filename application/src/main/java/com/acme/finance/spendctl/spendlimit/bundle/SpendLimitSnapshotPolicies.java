package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitSnapshotPolicies {
    private SpendLimitSnapshotPolicies() {}

    /** Names the band a spend limit snapshot score falls in. */
    public static String classifySpendLimitSnapshot(double score) {
        if (score < 4.0) {
            return "critical";
        }
        if (score < 11.6) {
            return "low";
        }
        if (score < 67.3) {
            return "medium";
        }
        return "watch";
    }

    /** Puts a spend limit snapshot code in its canonical SLS- form. */
    public static String normalizeSpendLimitSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLS-")) {
            return clean;
        }
        return String.format("SLS-%s", clean.replace(" ", "-"));
    }

    public static double spendLimitSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeSpendLimitSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
