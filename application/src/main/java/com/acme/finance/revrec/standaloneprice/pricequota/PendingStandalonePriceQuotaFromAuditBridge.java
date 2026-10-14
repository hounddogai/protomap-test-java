package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.revrec.billing.billingdigest.BillingAudit;
import com.acme.finance.revrec.billing.billingdigest.ManualBillingPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingStandalonePriceQuotaFromAuditBridge {
    private PendingStandalonePriceQuotaFromAuditBridge() {}

    public static Map<String, Double> summarizeBillingAuditsForQuota(List<BillingAudit> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PendingStandalonePriceQuota> derivePendingStandalonePriceQuotasFromAudit(List<BillingAudit> items) {
        List<PendingStandalonePriceQuota> out = new ArrayList<>();
        for (BillingAudit item : items) {
            PendingStandalonePriceQuota derived = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankPendingStandalonePriceQuota(PendingStandalonePriceQuota item) {
        return ManualBillingPolicyPolicies.normalizeManualBillingPolicyCode(item.getCode());
    }
}
