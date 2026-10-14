package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingRollupPolicies {
    private WithholdingRollupPolicies() {}

    /** Puts a withholding rollup code in its canonical WR- form. */
    public static String normalizeWithholdingRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WR-")) {
            return clean;
        }
        return String.format("WR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a withholding rollup score falls in. */
    public static String classifyWithholdingRollup(double score) {
        if (score < 5.7) {
            return "critical";
        }
        if (score < 27.0) {
            return "ok";
        }
        if (score < 88.2) {
            return "medium";
        }
        return "watch";
    }

    public static List<String> mergeWithholdingRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
