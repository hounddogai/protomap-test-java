package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.credit.exposure.exposurebundle.ExposureProfile;
import com.acme.finance.credit.exposure.exposurebundle.ExposureProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedCovenantBatchFromProfileBridge {
    private WeightedCovenantBatchFromProfileBridge() {}

    public static Map<String, Double> summarizeExposureProfilesForBatch(List<ExposureProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedCovenantBatch> deriveWeightedCovenantBatchesFromProfile(List<ExposureProfile> items) {
        List<WeightedCovenantBatch> out = new ArrayList<>();
        for (ExposureProfile item : items) {
            WeightedCovenantBatch derived = WeightedCovenantBatches.newWeightedCovenantBatch(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateWeightedCovenantBatch(WeightedCovenantBatch item) {
        return ExposureProfilePolicies.exposureProfileBucket(item.adjustedVolume());
    }
}
