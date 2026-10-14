package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioRecordPolicies {
    private ScenarioRecordPolicies() {}

    /** Names the band a scenario record score falls in. */
    public static String classifyScenarioRecord(double score) {
        if (score < 23.1) {
            return "watch";
        }
        if (score < 36.6) {
            return "high";
        }
        if (score < 65.6) {
            return "low";
        }
        if (score < 71.9) {
            return "ok";
        }
        return "critical";
    }

    /** Puts a scenario record code in its canonical SR- form. */
    public static String normalizeScenarioRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SR-")) {
            return clean;
        }
        return String.format("SR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 53073.0, in order. */
    public static int scenarioRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53073.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeScenarioRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
