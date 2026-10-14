package com.acme.finance.credit.creditline.score;

import com.acme.finance.credit.limitbreach.milestone.PrimaryLimitBreachCheckpoint;
import com.acme.finance.credit.limitbreach.milestone.PrimaryLimitBreachCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineManifestFromCheckpointBridge {
    private CreditLineManifestFromCheckpointBridge() {}

    public static Map<String, Double> summarizePrimaryLimitBreachCheckpointsForManifest(List<PrimaryLimitBreachCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryLimitBreachCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineManifest> deriveCreditLineManifestsFromCheckpoint(List<PrimaryLimitBreachCheckpoint> items) {
        List<CreditLineManifest> out = new ArrayList<>();
        for (PrimaryLimitBreachCheckpoint item : items) {
            CreditLineManifest derived = CreditLineManifests.newCreditLineManifest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planCreditLineManifest(CreditLineManifest item) {
        return PrimaryLimitBreachCheckpointPolicies.primaryLimitBreachCheckpointBucket(item.projectedValue());
    }
}
