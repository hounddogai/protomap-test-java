package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.revrec.standaloneprice.checkpoint.StandalonePriceCheckpointPolicies;
import com.acme.finance.revrec.standaloneprice.checkpoint.StandalonePriceClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceQuotaFromClaimBridge {
    private StandalonePriceQuotaFromClaimBridge() {}

    public static Map<String, Double> summarizeStandalonePriceClaimsForQuota(List<StandalonePriceClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceQuota> deriveStandalonePriceQuotasFromClaim(List<StandalonePriceClaim> items) {
        List<StandalonePriceQuota> out = new ArrayList<>();
        for (StandalonePriceClaim item : items) {
            StandalonePriceQuota derived = StandalonePriceQuotas.newStandalonePriceQuota(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStandalonePriceQuota(StandalonePriceQuota item) {
        return StandalonePriceCheckpointPolicies.classifyStandalonePriceCheckpoint(item.projectedLoad());
    }
}
