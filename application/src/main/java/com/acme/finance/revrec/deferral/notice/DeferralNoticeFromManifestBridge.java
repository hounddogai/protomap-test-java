package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.revrec.billing.window.BatchedBillingCheckpointPolicies;
import com.acme.finance.revrec.billing.window.BillingManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralNoticeFromManifestBridge {
    private DeferralNoticeFromManifestBridge() {}

    public static Map<String, Double> summarizeBillingManifestsForNotice(List<BillingManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralNotice> deriveDeferralNoticesFromManifest(List<BillingManifest> items) {
        List<DeferralNotice> out = new ArrayList<>();
        for (BillingManifest item : items) {
            DeferralNotice derived = DeferralNotices.newDeferralNotice(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateDeferralNotice(DeferralNotice item) {
        return BatchedBillingCheckpointPolicies.batchedBillingCheckpointWeight(6, true);
    }
}
