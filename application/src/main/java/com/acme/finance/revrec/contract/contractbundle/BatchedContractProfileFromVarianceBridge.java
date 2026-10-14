package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.revrec.schedule.rollup.AdaptiveScheduleVariance;
import com.acme.finance.revrec.schedule.rollup.LegacyScheduleThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedContractProfileFromVarianceBridge {
    private BatchedContractProfileFromVarianceBridge() {}

    public static Map<String, Double> summarizeAdaptiveScheduleVariancesForProfile(List<AdaptiveScheduleVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveScheduleVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedContractProfile> deriveBatchedContractProfilesFromVariance(List<AdaptiveScheduleVariance> items) {
        List<BatchedContractProfile> out = new ArrayList<>();
        for (AdaptiveScheduleVariance item : items) {
            BatchedContractProfile derived = BatchedContractProfiles.newBatchedContractProfile(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignBatchedContractProfile(BatchedContractProfile item) {
        return LegacyScheduleThresholdPolicies.legacyScheduleThresholdBucket(item.projectedExposure());
    }
}
