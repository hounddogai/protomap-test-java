package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.leasing.remeasurement.remeasurementsummary.RemeasurementSegment;
import com.acme.finance.leasing.remeasurement.remeasurementsummary.RollingRemeasurementCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedRenewalRuleFromSegmentBridge {
    private BatchedRenewalRuleFromSegmentBridge() {}

    public static Map<String, Double> summarizeRemeasurementSegmentsForRule(List<RemeasurementSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedRenewalRule> deriveBatchedRenewalRulesFromSegment(List<RemeasurementSegment> items) {
        List<BatchedRenewalRule> out = new ArrayList<>();
        for (RemeasurementSegment item : items) {
            BatchedRenewalRule derived = BatchedRenewalRules.newBatchedRenewalRule(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchBatchedRenewalRule(BatchedRenewalRule item) {
        return RollingRemeasurementCheckpointPolicies.normalizeRollingRemeasurementCheckpointCode(item.getCode());
    }
}
