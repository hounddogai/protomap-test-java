package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPlanVersionRollupPolicies {
    private StrictPlanVersionRollupPolicies() {}

    /** Puts a strict plan version rollup code in its canonical SPVR- form. */
    public static String normalizeStrictPlanVersionRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPVR-")) {
            return clean;
        }
        return String.format("SPVR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict plan version rollup score falls in. */
    public static String classifyStrictPlanVersionRollup(double score) {
        if (score < 2.7) {
            return "minimal";
        }
        if (score < 6.0) {
            return "medium";
        }
        if (score < 13.2) {
            return "low";
        }
        if (score < 37.3) {
            return "ok";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 23772.0, in order. */
    public static int strictPlanVersionRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23772.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeStrictPlanVersionRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
