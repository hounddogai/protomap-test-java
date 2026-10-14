package com.acme.finance.revrec.billing.target;

import com.acme.finance.revrec.standaloneprice.score.ManualStandalonePriceMilestonePolicies;
import com.acme.finance.revrec.standaloneprice.score.PrimaryStandalonePriceScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultBillingSnapshotFromScoreBridge {
    private DefaultBillingSnapshotFromScoreBridge() {}

    public static Map<String, Double> summarizePrimaryStandalonePriceScoresForSnapshot(List<PrimaryStandalonePriceScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryStandalonePriceScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultBillingSnapshot> deriveDefaultBillingSnapshotsFromScore(List<PrimaryStandalonePriceScore> items) {
        List<DefaultBillingSnapshot> out = new ArrayList<>();
        for (PrimaryStandalonePriceScore item : items) {
            DefaultBillingSnapshot derived = DefaultBillingSnapshots.newDefaultBillingSnapshot(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceDefaultBillingSnapshot(DefaultBillingSnapshot item) {
        return ManualStandalonePriceMilestonePolicies.classifyManualStandalonePriceMilestone(item.projectedVolume());
    }
}
