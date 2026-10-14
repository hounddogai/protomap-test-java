package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredVendorSpendMilestonePolicies {
    private TieredVendorSpendMilestonePolicies() {}

    public static int tieredVendorSpendMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a tiered vendor spend milestone score falls in. */
    public static String classifyTieredVendorSpendMilestone(double score) {
        if (score < 76.9) {
            return "high";
        }
        if (score < 83.2) {
            return "elevated";
        }
        if (score < 97.6) {
            return "medium";
        }
        return "minimal";
    }

    public static List<String> mergeTieredVendorSpendMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a tiered vendor spend milestone code in its canonical TVSM- form. */
    public static String normalizeTieredVendorSpendMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TVSM-")) {
            return clean;
        }
        return String.format("TVSM-%s", clean.replace(" ", "-"));
    }
}
