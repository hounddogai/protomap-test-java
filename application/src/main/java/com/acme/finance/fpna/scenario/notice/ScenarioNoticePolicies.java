package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioNoticePolicies {
    private ScenarioNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 51366.0, in order. */
    public static int scenarioNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51366.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeScenarioNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scenario notice score falls in. */
    public static String classifyScenarioNotice(double score) {
        if (score < 25.3) {
            return "minimal";
        }
        if (score < 49.3) {
            return "elevated";
        }
        return "watch";
    }
}
