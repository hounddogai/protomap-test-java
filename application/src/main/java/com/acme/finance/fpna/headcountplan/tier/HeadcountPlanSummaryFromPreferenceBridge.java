package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.fpna.variance.preference.VariancePreference;
import com.acme.finance.fpna.variance.preference.VariancePreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanSummaryFromPreferenceBridge {
    private HeadcountPlanSummaryFromPreferenceBridge() {}

    public static Map<String, Double> summarizeVariancePreferencesForSummary(List<VariancePreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VariancePreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanSummary> deriveHeadcountPlanSummariesFromPreference(List<VariancePreference> items) {
        List<HeadcountPlanSummary> out = new ArrayList<>();
        for (VariancePreference item : items) {
            HeadcountPlanSummary derived = HeadcountPlanSummaries.newHeadcountPlanSummary(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateHeadcountPlanSummary(HeadcountPlanSummary item) {
        return VariancePreferencePolicies.normalizeVariancePreferenceCode(item.getCode());
    }
}
