package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPeriodCloseBatchPolicies {
    private SeasonalPeriodCloseBatchPolicies() {}

    /** Puts a seasonal period close batch code in its canonical SPCB- form. */
    public static String normalizeSeasonalPeriodCloseBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPCB-")) {
            return clean;
        }
        return String.format("SPCB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeSeasonalPeriodCloseBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a seasonal period close batch score falls in. */
    public static String classifySeasonalPeriodCloseBatch(double score) {
        if (score < 72.2) {
            return "watch";
        }
        if (score < 72.3) {
            return "ok";
        }
        if (score < 90.4) {
            return "minimal";
        }
        if (score < 95.0) {
            return "low";
        }
        return "elevated";
    }
}
