package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionTier;
import com.acme.finance.cashmgmt.cashposition.forecast.CashPositionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepQuotaFromTierBridge {
    private SweepQuotaFromTierBridge() {}

    public static Map<String, Double> summarizeCashPositionTiersForQuota(List<CashPositionTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SweepQuota> deriveSweepQuotasFromTier(List<CashPositionTier> items) {
        List<SweepQuota> out = new ArrayList<>();
        for (CashPositionTier item : items) {
            SweepQuota derived = SweepQuotas.newSweepQuota(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveSweepQuota(SweepQuota item) {
        return CashPositionTierPolicies.cashPositionTierWeight(1, true);
    }
}
