package com.acme.finance.regreport.validation.group;

import com.acme.finance.regreport.filing.quota.FilingTier;
import com.acme.finance.regreport.filing.quota.FilingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationGroupFromTierBridge {
    private ValidationGroupFromTierBridge() {}

    public static Map<String, Double> summarizeFilingTiersForGroup(List<FilingTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationGroup> deriveValidationGroupsFromTier(List<FilingTier> items) {
        List<ValidationGroup> out = new ArrayList<>();
        for (FilingTier item : items) {
            ValidationGroup derived = ValidationGroups.newValidationGroup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeValidationGroup(ValidationGroup item) {
        return FilingTierPolicies.classifyFilingTier(item.measuredValue());
    }
}
