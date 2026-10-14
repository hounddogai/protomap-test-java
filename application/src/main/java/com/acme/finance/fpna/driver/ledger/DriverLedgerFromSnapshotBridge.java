package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.fpna.headcountplan.milestone.FallbackHeadcountPlanSnapshot;
import com.acme.finance.fpna.headcountplan.milestone.FallbackHeadcountPlanSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverLedgerFromSnapshotBridge {
    private DriverLedgerFromSnapshotBridge() {}

    public static Map<String, Double> summarizeFallbackHeadcountPlanSnapshotsForLedger(List<FallbackHeadcountPlanSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackHeadcountPlanSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DriverLedger> deriveDriverLedgersFromSnapshot(List<FallbackHeadcountPlanSnapshot> items) {
        List<DriverLedger> out = new ArrayList<>();
        for (FallbackHeadcountPlanSnapshot item : items) {
            DriverLedger derived = DriverLedgers.newDriverLedger(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceDriverLedger(DriverLedger item) {
        return FallbackHeadcountPlanSnapshotPolicies.fallbackHeadcountPlanSnapshotBucket(item.weightedValue());
    }
}
