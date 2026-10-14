package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.credit.collateral.threshold.GlobalCollateralLedger;
import com.acme.finance.credit.collateral.threshold.PendingCollateralMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryLimitBreachSnapshotFromLedgerBridge {
    private PrimaryLimitBreachSnapshotFromLedgerBridge() {}

    public static Map<String, Double> summarizeGlobalCollateralLedgersForSnapshot(List<GlobalCollateralLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalCollateralLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryLimitBreachSnapshot> derivePrimaryLimitBreachSnapshotsFromLedger(List<GlobalCollateralLedger> items) {
        List<PrimaryLimitBreachSnapshot> out = new ArrayList<>();
        for (GlobalCollateralLedger item : items) {
            PrimaryLimitBreachSnapshot derived = PrimaryLimitBreachSnapshots.newPrimaryLimitBreachSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyPrimaryLimitBreachSnapshot(PrimaryLimitBreachSnapshot item) {
        return PendingCollateralMetricPolicies.classifyPendingCollateralMetric(item.measuredValue());
    }
}
