package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.investor.nav.tier.NavTier;
import com.acme.finance.investor.nav.tier.NavTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalCapitalCallMappingFromTierBridge {
    private GlobalCapitalCallMappingFromTierBridge() {}

    public static Map<String, Double> summarizeNavTiersForMapping(List<NavTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NavTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalCapitalCallMapping> deriveGlobalCapitalCallMappingsFromTier(List<NavTier> items) {
        List<GlobalCapitalCallMapping> out = new ArrayList<>();
        for (NavTier item : items) {
            GlobalCapitalCallMapping derived = GlobalCapitalCallMappings.newGlobalCapitalCallMapping(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchGlobalCapitalCallMapping(GlobalCapitalCallMapping item) {
        return NavTierPolicies.normalizeNavTierCode(item.getCode());
    }
}
