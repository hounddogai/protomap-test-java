package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.revrec.standaloneprice.quota.StandalonePriceQuotaPolicies;
import com.acme.finance.revrec.standaloneprice.quota.StandalonePriceTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralBatchFromTierBridge {
    private DeferralBatchFromTierBridge() {}

    public static Map<String, Double> summarizeStandalonePriceTiersForBatch(List<StandalonePriceTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralBatch> deriveDeferralBatchesFromTier(List<StandalonePriceTier> items) {
        List<DeferralBatch> out = new ArrayList<>();
        for (StandalonePriceTier item : items) {
            DeferralBatch derived = DeferralBatches.newDeferralBatch(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeDeferralBatchExtra(DeferralBatch item) {
        return StandalonePriceQuotaPolicies.standalonePriceQuotaBucket(item.adjustedValue());
    }
}
