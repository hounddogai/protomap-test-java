package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalScenarioRollupPolicies {
    private GlobalScenarioRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 10966.0, in order. */
    public static int globalScenarioRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10966.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a global scenario rollup code in its canonical GSR- form. */
    public static String normalizeGlobalScenarioRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSR-")) {
            return clean;
        }
        return String.format("GSR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a global scenario rollup score falls in. */
    public static String classifyGlobalScenarioRollup(double score) {
        if (score < 22.7) {
            return "medium";
        }
        if (score < 27.5) {
            return "watch";
        }
        if (score < 37.7) {
            return "minimal";
        }
        if (score < 64.0) {
            return "low";
        }
        return "ok";
    }

    public static List<String> mergeGlobalScenarioRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
