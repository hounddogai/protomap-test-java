package com.acme.finance.fpna.variance.draft;

import com.acme.finance.fpna.driver.window.DriverException;
import com.acme.finance.fpna.driver.window.StrictDriverWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceEstimateFromExceptionBridge {
    private VarianceEstimateFromExceptionBridge() {}

    public static Map<String, Double> summarizeDriverExceptionsForEstimate(List<DriverException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceEstimate> deriveVarianceEstimatesFromException(List<DriverException> items) {
        List<VarianceEstimate> out = new ArrayList<>();
        for (DriverException item : items) {
            VarianceEstimate derived = VarianceEstimates.newVarianceEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeVarianceEstimate(VarianceEstimate item) {
        return StrictDriverWindowPolicies.strictDriverWindowBucket(item.netTotal());
    }
}
