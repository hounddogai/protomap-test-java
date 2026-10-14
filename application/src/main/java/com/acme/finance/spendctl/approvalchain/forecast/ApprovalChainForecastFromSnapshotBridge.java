package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.spendctl.purchasecard.quota.PurchaseCardRecordPolicies;
import com.acme.finance.spendctl.purchasecard.quota.PurchaseCardSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainForecastFromSnapshotBridge {
    private ApprovalChainForecastFromSnapshotBridge() {}

    public static Map<String, Double> summarizePurchaseCardSnapshotsForForecast(List<PurchaseCardSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainForecast> deriveApprovalChainForecastsFromSnapshot(List<PurchaseCardSnapshot> items) {
        List<ApprovalChainForecast> out = new ArrayList<>();
        for (PurchaseCardSnapshot item : items) {
            ApprovalChainForecast derived = ApprovalChainForecasts.newApprovalChainForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyApprovalChainForecastExtra(ApprovalChainForecast item) {
        return PurchaseCardRecordPolicies.normalizePurchaseCardRecordCode(item.getCode());
    }
}
