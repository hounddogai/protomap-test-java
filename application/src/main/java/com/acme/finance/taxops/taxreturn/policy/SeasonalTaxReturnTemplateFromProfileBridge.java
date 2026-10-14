package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.taxops.withholding.profile.StrictWithholdingProfile;
import com.acme.finance.taxops.withholding.profile.WithholdingRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalTaxReturnTemplateFromProfileBridge {
    private SeasonalTaxReturnTemplateFromProfileBridge() {}

    public static Map<String, Double> summarizeStrictWithholdingProfilesForTemplate(List<StrictWithholdingProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictWithholdingProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalTaxReturnTemplate> deriveSeasonalTaxReturnTemplatesFromProfile(List<StrictWithholdingProfile> items) {
        List<SeasonalTaxReturnTemplate> out = new ArrayList<>();
        for (StrictWithholdingProfile item : items) {
            SeasonalTaxReturnTemplate derived = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeSeasonalTaxReturnTemplate(SeasonalTaxReturnTemplate item) {
        return WithholdingRollupPolicies.classifyWithholdingRollup(item.measuredValue());
    }
}
