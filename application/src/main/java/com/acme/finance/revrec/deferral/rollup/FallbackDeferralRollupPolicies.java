package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDeferralRollupPolicies {
    private FallbackDeferralRollupPolicies() {}

    /** Puts a fallback deferral rollup code in its canonical FDR- form. */
    public static String normalizeFallbackDeferralRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FDR-")) {
            return clean;
        }
        return String.format("FDR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFallbackDeferralRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a fallback deferral rollup score falls in. */
    public static String classifyFallbackDeferralRollup(double score) {
        if (score < 26.6) {
            return "ok";
        }
        if (score < 69.1) {
            return "critical";
        }
        if (score < 71.2) {
            return "medium";
        }
        if (score < 87.5) {
            return "watch";
        }
        return "elevated";
    }

    public static double fallbackDeferralRollupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
