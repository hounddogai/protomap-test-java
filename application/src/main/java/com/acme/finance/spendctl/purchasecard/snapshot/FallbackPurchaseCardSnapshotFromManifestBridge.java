package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.spendctl.purchasecard.budget.PurchaseCardGroupPolicies;
import com.acme.finance.spendctl.purchasecard.budget.PurchaseCardManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPurchaseCardSnapshotFromManifestBridge {
    private FallbackPurchaseCardSnapshotFromManifestBridge() {}

    public static Map<String, Double> summarizePurchaseCardManifestsForSnapshot(List<PurchaseCardManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPurchaseCardSnapshot> deriveFallbackPurchaseCardSnapshotsFromManifest(List<PurchaseCardManifest> items) {
        List<FallbackPurchaseCardSnapshot> out = new ArrayList<>();
        for (PurchaseCardManifest item : items) {
            FallbackPurchaseCardSnapshot derived = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleFallbackPurchaseCardSnapshot(FallbackPurchaseCardSnapshot item) {
        return PurchaseCardGroupPolicies.purchaseCardGroupWeight(9, true);
    }
}
