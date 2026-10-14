package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.taxops.withholding.checkpoint.WithholdingSchedulePolicies;
import com.acme.finance.taxops.withholding.checkpoint.WithholdingScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionCheckpointFromScoreBridge {
    private ProvisionCheckpointFromScoreBridge() {}

    public static Map<String, Double> summarizeWithholdingScoresForCheckpoint(List<WithholdingScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionCheckpoint> deriveProvisionCheckpointsFromScore(List<WithholdingScore> items) {
        List<ProvisionCheckpoint> out = new ArrayList<>();
        for (WithholdingScore item : items) {
            ProvisionCheckpoint derived = ProvisionCheckpoints.newProvisionCheckpoint(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileProvisionCheckpoint(ProvisionCheckpoint item) {
        return WithholdingSchedulePolicies.classifyWithholdingSchedule(item.adjustedTotal());
    }
}
