package com.acme.finance.revrec.billing.digest;

import com.acme.finance.revrec.standaloneprice.ledger.StandalonePriceOverride;
import com.acme.finance.revrec.standaloneprice.ledger.StandalonePriceOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingDigestFromOverrideBridge {
    private BillingDigestFromOverrideBridge() {}

    public static Map<String, Double> summarizeStandalonePriceOverridesForDigest(List<StandalonePriceOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BillingDigest> deriveBillingDigestsFromOverride(List<StandalonePriceOverride> items) {
        List<BillingDigest> out = new ArrayList<>();
        for (StandalonePriceOverride item : items) {
            BillingDigest derived = BillingDigests.newBillingDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeBillingDigest(BillingDigest item) {
        return StandalonePriceOverridePolicies.standalonePriceOverrideWeight(6, true);
    }
}
