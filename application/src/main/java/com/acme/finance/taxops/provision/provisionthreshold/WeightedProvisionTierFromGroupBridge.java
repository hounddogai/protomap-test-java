package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.taxops.taxreturn.draft.BatchedTaxReturnGroup;
import com.acme.finance.taxops.taxreturn.draft.DefaultTaxReturnRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedProvisionTierFromGroupBridge {
    private WeightedProvisionTierFromGroupBridge() {}

    public static Map<String, Double> summarizeBatchedTaxReturnGroupsForTier(List<BatchedTaxReturnGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedTaxReturnGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedProvisionTier> deriveWeightedProvisionTiersFromGroup(List<BatchedTaxReturnGroup> items) {
        List<WeightedProvisionTier> out = new ArrayList<>();
        for (BatchedTaxReturnGroup item : items) {
            WeightedProvisionTier derived = WeightedProvisionTiers.newWeightedProvisionTier(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchWeightedProvisionTier(WeightedProvisionTier item) {
        return DefaultTaxReturnRequestPolicies.defaultTaxReturnRequestWeight(8, true);
    }
}
