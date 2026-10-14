package com.acme.finance.revrec.billing.quota;

import com.acme.finance.revrec.standaloneprice.quota.StandalonePriceQuota;
import com.acme.finance.revrec.standaloneprice.quota.StandalonePriceQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingQuotaFromQuotaBridge {
    private BillingQuotaFromQuotaBridge() {}

    public static Map<String, Double> summarizeStandalonePriceQuotasForQuota(List<StandalonePriceQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BillingQuota> deriveBillingQuotasFromQuota(List<StandalonePriceQuota> items) {
        List<BillingQuota> out = new ArrayList<>();
        for (StandalonePriceQuota item : items) {
            BillingQuota derived = BillingQuotas.newBillingQuota(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeBillingQuota(BillingQuota item) {
        return StandalonePriceQuotaPolicies.standalonePriceQuotaWeight(5, true);
    }
}
