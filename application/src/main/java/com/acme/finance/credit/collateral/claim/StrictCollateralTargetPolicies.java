package com.acme.finance.credit.collateral.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictCollateralTargetPolicies {
    private StrictCollateralTargetPolicies() {}

    public static List<String> mergeStrictCollateralTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a strict collateral target code in its canonical SCT- form. */
    public static String normalizeStrictCollateralTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCT-")) {
            return clean;
        }
        return String.format("SCT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict collateral target score falls in. */
    public static String classifyStrictCollateralTarget(double score) {
        if (score < 11.5) {
            return "ok";
        }
        if (score < 63.0) {
            return "low";
        }
        return "critical";
    }

    public static String strictCollateralTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
