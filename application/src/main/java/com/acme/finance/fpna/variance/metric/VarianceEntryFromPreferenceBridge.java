package com.acme.finance.fpna.variance.metric;

import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanBatchPolicies;
import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceEntryFromPreferenceBridge {
    private VarianceEntryFromPreferenceBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanPreferencesForEntry(List<HeadcountPlanPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceEntry> deriveVarianceEntriesFromPreference(List<HeadcountPlanPreference> items) {
        List<VarianceEntry> out = new ArrayList<>();
        for (HeadcountPlanPreference item : items) {
            VarianceEntry derived = VarianceEntries.newVarianceEntry(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyVarianceEntryExtra(VarianceEntry item) {
        return HeadcountPlanBatchPolicies.headcountPlanBatchBucket(item.projectedExposure());
    }
}
