package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.revrec.standaloneprice.pricequota.PendingStandalonePriceQuota;
import com.acme.finance.revrec.standaloneprice.pricequota.PendingStandalonePriceQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPerformanceObligationAgreementFromQuotaBridge {
    private GlobalPerformanceObligationAgreementFromQuotaBridge() {}

    public static Map<String, Double> summarizePendingStandalonePriceQuotasForAgreement(List<PendingStandalonePriceQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingStandalonePriceQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPerformanceObligationAgreement> deriveGlobalPerformanceObligationAgreementsFromQuota(List<PendingStandalonePriceQuota> items) {
        List<GlobalPerformanceObligationAgreement> out = new ArrayList<>();
        for (PendingStandalonePriceQuota item : items) {
            GlobalPerformanceObligationAgreement derived = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitGlobalPerformanceObligationAgreement(GlobalPerformanceObligationAgreement item) {
        return PendingStandalonePriceQuotaPolicies.pendingStandalonePriceQuotaWeight(5, true);
    }
}
