package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLeaseRollupPolicies {
    private ManualLeaseRollupPolicies() {}

    /** Names the band a manual lease rollup score falls in. */
    public static String classifyManualLeaseRollup(double score) {
        if (score < 62.4) {
            return "elevated";
        }
        if (score < 72.0) {
            return "high";
        }
        if (score < 79.2) {
            return "ok";
        }
        return "watch";
    }

    public static List<String> mergeManualLeaseRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a manual lease rollup code in its canonical MLR- form. */
    public static String normalizeManualLeaseRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MLR-")) {
            return clean;
        }
        return String.format("MLR-%s", clean.replace(" ", "-"));
    }
}
