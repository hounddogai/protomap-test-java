package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.revrec.billing.quota.BillingBundle;
import com.acme.finance.revrec.billing.quota.BillingQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralBatchFromBundleBridge {
    private DeferralBatchFromBundleBridge() {}

    public static Map<String, Double> summarizeBillingBundlesForBatch(List<BillingBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralBatch> deriveDeferralBatchesFromBundle(List<BillingBundle> items) {
        List<DeferralBatch> out = new ArrayList<>();
        for (BillingBundle item : items) {
            DeferralBatch derived = DeferralBatches.newDeferralBatch(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeDeferralBatch(DeferralBatch item) {
        return BillingQuotaPolicies.billingQuotaBucket(item.adjustedValue());
    }
}
