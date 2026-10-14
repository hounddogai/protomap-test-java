package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.revrec.billing.window.BatchedBillingCheckpoint;
import com.acme.finance.revrec.billing.window.BillingPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryStandalonePriceScoreFromCheckpointBridge {
    private PrimaryStandalonePriceScoreFromCheckpointBridge() {}

    public static Map<String, Double> summarizeBatchedBillingCheckpointsForScore(List<BatchedBillingCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedBillingCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryStandalonePriceScore> derivePrimaryStandalonePriceScoresFromCheckpoint(List<BatchedBillingCheckpoint> items) {
        List<PrimaryStandalonePriceScore> out = new ArrayList<>();
        for (BatchedBillingCheckpoint item : items) {
            PrimaryStandalonePriceScore derived = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankPrimaryStandalonePriceScore(PrimaryStandalonePriceScore item) {
        return BillingPreferencePolicies.classifyBillingPreference(item.weightedValue());
    }
}
