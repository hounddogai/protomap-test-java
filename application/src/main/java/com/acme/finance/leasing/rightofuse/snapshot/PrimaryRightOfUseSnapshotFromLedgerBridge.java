package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.leasing.remeasurement.plan.LenientRemeasurementLedger;
import com.acme.finance.leasing.remeasurement.plan.LenientRemeasurementLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryRightOfUseSnapshotFromLedgerBridge {
    private PrimaryRightOfUseSnapshotFromLedgerBridge() {}

    public static Map<String, Double> summarizeLenientRemeasurementLedgersForSnapshot(List<LenientRemeasurementLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientRemeasurementLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryRightOfUseSnapshot> derivePrimaryRightOfUseSnapshotsFromLedger(List<LenientRemeasurementLedger> items) {
        List<PrimaryRightOfUseSnapshot> out = new ArrayList<>();
        for (LenientRemeasurementLedger item : items) {
            PrimaryRightOfUseSnapshot derived = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizePrimaryRightOfUseSnapshot(PrimaryRightOfUseSnapshot item) {
        return LenientRemeasurementLedgerPolicies.normalizeLenientRemeasurementLedgerCode(item.getCode());
    }
}
