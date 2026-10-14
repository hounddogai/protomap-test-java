package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.taxops.withholding.bundle.WithholdingManifestPolicies;
import com.acme.finance.taxops.withholding.bundle.WithholdingRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotTierFromRequestBridge {
    private TaxLotTierFromRequestBridge() {}

    public static Map<String, Double> summarizeWithholdingRequestsForTier(List<WithholdingRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotTier> deriveTaxLotTiersFromRequest(List<WithholdingRequest> items) {
        List<TaxLotTier> out = new ArrayList<>();
        for (WithholdingRequest item : items) {
            TaxLotTier derived = TaxLotTiers.newTaxLotTier(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double classifyTaxLotTierExtra(TaxLotTier item) {
        return WithholdingManifestPolicies.withholdingManifestWeight(5, true);
    }
}
