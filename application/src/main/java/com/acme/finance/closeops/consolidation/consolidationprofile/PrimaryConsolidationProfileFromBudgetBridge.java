package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.closeops.consolidation.consolidationtarget.ConsolidationBudget;
import com.acme.finance.closeops.consolidation.consolidationtarget.ConsolidationBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryConsolidationProfileFromBudgetBridge {
    private PrimaryConsolidationProfileFromBudgetBridge() {}

    public static Map<String, Double> summarizeConsolidationBudgetsForProfile(List<ConsolidationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryConsolidationProfile> derivePrimaryConsolidationProfilesFromBudget(List<ConsolidationBudget> items) {
        List<PrimaryConsolidationProfile> out = new ArrayList<>();
        for (ConsolidationBudget item : items) {
            PrimaryConsolidationProfile derived = PrimaryConsolidationProfiles.newPrimaryConsolidationProfile(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scorePrimaryConsolidationProfile(PrimaryConsolidationProfile item) {
        return ConsolidationBudgetPolicies.consolidationBudgetWeight(1, true);
    }
}
