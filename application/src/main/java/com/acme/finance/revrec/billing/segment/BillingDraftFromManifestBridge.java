package com.acme.finance.revrec.billing.segment;

import com.acme.finance.revrec.standaloneprice.manifest.CappedStandalonePriceClaimPolicies;
import com.acme.finance.revrec.standaloneprice.manifest.StandalonePriceManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingDraftFromManifestBridge {
    private BillingDraftFromManifestBridge() {}

    public static Map<String, Double> summarizeStandalonePriceManifestsForDraft(List<StandalonePriceManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<BillingDraft> deriveBillingDraftsFromManifest(List<StandalonePriceManifest> items) {
        List<BillingDraft> out = new ArrayList<>();
        for (StandalonePriceManifest item : items) {
            BillingDraft derived = BillingDrafts.newBillingDraft(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateBillingDraft(BillingDraft item) {
        return CappedStandalonePriceClaimPolicies.classifyCappedStandalonePriceClaim(item.effectiveLoad());
    }
}
