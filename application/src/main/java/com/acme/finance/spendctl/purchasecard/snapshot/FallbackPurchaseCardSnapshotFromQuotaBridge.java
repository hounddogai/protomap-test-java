package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.spendctl.spendlimit.notice.DefaultSpendLimitQuota;
import com.acme.finance.spendctl.spendlimit.notice.RollingSpendLimitPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPurchaseCardSnapshotFromQuotaBridge {
    private FallbackPurchaseCardSnapshotFromQuotaBridge() {}

    public static Map<String, Double> summarizeDefaultSpendLimitQuotasForSnapshot(List<DefaultSpendLimitQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultSpendLimitQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPurchaseCardSnapshot> deriveFallbackPurchaseCardSnapshotsFromQuota(List<DefaultSpendLimitQuota> items) {
        List<FallbackPurchaseCardSnapshot> out = new ArrayList<>();
        for (DefaultSpendLimitQuota item : items) {
            FallbackPurchaseCardSnapshot derived = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleFallbackPurchaseCardSnapshotExtra(FallbackPurchaseCardSnapshot item) {
        return RollingSpendLimitPreferencePolicies.rollingSpendLimitPreferenceWeight(7, true);
    }
}
