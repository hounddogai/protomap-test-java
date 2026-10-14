package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.taxops.nexus.nexusestimate.RollingNexusPreference;
import com.acme.finance.taxops.nexus.nexusestimate.SeasonalNexusEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxLotDraftFromPreferenceBridge {
    private TaxLotDraftFromPreferenceBridge() {}

    public static Map<String, Double> summarizeRollingNexusPreferencesForDraft(List<RollingNexusPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingNexusPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TaxLotDraft> deriveTaxLotDraftsFromPreference(List<RollingNexusPreference> items) {
        List<TaxLotDraft> out = new ArrayList<>();
        for (RollingNexusPreference item : items) {
            TaxLotDraft derived = TaxLotDrafts.newTaxLotDraft(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankTaxLotDraft(TaxLotDraft item) {
        return SeasonalNexusEstimatePolicies.seasonalNexusEstimateBucket(item.measuredValue());
    }
}
