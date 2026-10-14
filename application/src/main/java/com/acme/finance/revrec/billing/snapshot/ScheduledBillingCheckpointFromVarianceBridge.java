package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.revrec.standaloneprice.request.GlobalStandalonePriceVariance;
import com.acme.finance.revrec.standaloneprice.request.GlobalStandalonePriceVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledBillingCheckpointFromVarianceBridge {
    private ScheduledBillingCheckpointFromVarianceBridge() {}

    public static Map<String, Double> summarizeGlobalStandalonePriceVariancesForCheckpoint(List<GlobalStandalonePriceVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalStandalonePriceVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledBillingCheckpoint> deriveScheduledBillingCheckpointsFromVariance(List<GlobalStandalonePriceVariance> items) {
        List<ScheduledBillingCheckpoint> out = new ArrayList<>();
        for (GlobalStandalonePriceVariance item : items) {
            ScheduledBillingCheckpoint derived = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreScheduledBillingCheckpoint(ScheduledBillingCheckpoint item) {
        return GlobalStandalonePriceVariancePolicies.globalStandalonePriceVarianceWeight(3, true);
    }
}
