package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.regreport.filing.manualfilingcheckpoint.ScheduledFilingProfile;
import com.acme.finance.regreport.filing.manualfilingcheckpoint.StrictFilingCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedFilingBatchFromProfileBridge {
    private CappedFilingBatchFromProfileBridge() {}

    public static Map<String, Double> summarizeScheduledFilingProfilesForBatch(List<ScheduledFilingProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledFilingProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedFilingBatch> deriveCappedFilingBatchesFromProfile(List<ScheduledFilingProfile> items) {
        List<CappedFilingBatch> out = new ArrayList<>();
        for (ScheduledFilingProfile item : items) {
            CappedFilingBatch derived = CappedFilingBatches.newCappedFilingBatch(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateCappedFilingBatch(CappedFilingBatch item) {
        return StrictFilingCheckpointPolicies.strictFilingCheckpointWeight(4, true);
    }
}
