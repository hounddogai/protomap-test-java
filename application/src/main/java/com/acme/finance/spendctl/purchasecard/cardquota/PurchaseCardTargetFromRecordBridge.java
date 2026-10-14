package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.spendctl.purchasecard.quota.PurchaseCardRecord;
import com.acme.finance.spendctl.purchasecard.quota.PurchaseCardSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardTargetFromRecordBridge {
    private PurchaseCardTargetFromRecordBridge() {}

    public static Map<String, Double> summarizePurchaseCardRecordsForTarget(List<PurchaseCardRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardTarget> derivePurchaseCardTargetsFromRecord(List<PurchaseCardRecord> items) {
        List<PurchaseCardTarget> out = new ArrayList<>();
        for (PurchaseCardRecord item : items) {
            PurchaseCardTarget derived = PurchaseCardTargets.newPurchaseCardTarget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitPurchaseCardTarget(PurchaseCardTarget item) {
        return PurchaseCardSnapshotPolicies.purchaseCardSnapshotBucket(item.weightedLoad());
    }
}
