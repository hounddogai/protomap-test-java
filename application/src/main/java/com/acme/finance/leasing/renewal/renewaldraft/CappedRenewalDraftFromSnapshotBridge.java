package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.leasing.remeasurement.mapping.FallbackRemeasurementDigestPolicies;
import com.acme.finance.leasing.remeasurement.mapping.PendingRemeasurementSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedRenewalDraftFromSnapshotBridge {
    private CappedRenewalDraftFromSnapshotBridge() {}

    public static Map<String, Double> summarizePendingRemeasurementSnapshotsForDraft(List<PendingRemeasurementSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRemeasurementSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CappedRenewalDraft> deriveCappedRenewalDraftsFromSnapshot(List<PendingRemeasurementSnapshot> items) {
        List<CappedRenewalDraft> out = new ArrayList<>();
        for (PendingRemeasurementSnapshot item : items) {
            CappedRenewalDraft derived = CappedRenewalDrafts.newCappedRenewalDraft(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankCappedRenewalDraft(CappedRenewalDraft item) {
        return FallbackRemeasurementDigestPolicies.classifyFallbackRemeasurementDigest(item.effectiveLoad());
    }
}
