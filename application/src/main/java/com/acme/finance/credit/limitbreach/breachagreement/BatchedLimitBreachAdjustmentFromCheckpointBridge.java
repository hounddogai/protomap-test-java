package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.credit.exposure.defaultexposurebundle.ExposureCheckpoint;
import com.acme.finance.credit.exposure.defaultexposurebundle.LegacyExposureBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedLimitBreachAdjustmentFromCheckpointBridge {
    private BatchedLimitBreachAdjustmentFromCheckpointBridge() {}

    public static Map<String, Double> summarizeExposureCheckpointsForAdjustment(List<ExposureCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedLimitBreachAdjustment> deriveBatchedLimitBreachAdjustmentsFromCheckpoint(List<ExposureCheckpoint> items) {
        List<BatchedLimitBreachAdjustment> out = new ArrayList<>();
        for (ExposureCheckpoint item : items) {
            BatchedLimitBreachAdjustment derived = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment(
                    item.getCode() + "-draft",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveBatchedLimitBreachAdjustment(BatchedLimitBreachAdjustment item) {
        return LegacyExposureBundlePolicies.classifyLegacyExposureBundle(item.adjustedExposure());
    }
}
