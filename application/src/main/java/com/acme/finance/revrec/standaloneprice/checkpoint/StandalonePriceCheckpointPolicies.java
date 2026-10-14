package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceCheckpointPolicies {
    private StandalonePriceCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 28948.0, in order. */
    public static int standalonePriceCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28948.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a standalone price checkpoint score falls in. */
    public static String classifyStandalonePriceCheckpoint(double score) {
        if (score < 10.9) {
            return "high";
        }
        if (score < 19.8) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergeStandalonePriceCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
