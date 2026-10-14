package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.leasing.amortization.amortizationcycle.AmortizationExceptionPolicies;
import com.acme.finance.leasing.amortization.amortizationcycle.AmortizationSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultLeaseTargetFromSegmentBridge {
    private DefaultLeaseTargetFromSegmentBridge() {}

    public static Map<String, Double> summarizeAmortizationSegmentsForTarget(List<AmortizationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultLeaseTarget> deriveDefaultLeaseTargetsFromSegment(List<AmortizationSegment> items) {
        List<DefaultLeaseTarget> out = new ArrayList<>();
        for (AmortizationSegment item : items) {
            DefaultLeaseTarget derived = DefaultLeaseTargets.newDefaultLeaseTarget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateDefaultLeaseTarget(DefaultLeaseTarget item) {
        return AmortizationExceptionPolicies.amortizationExceptionBucket(item.effectiveTotal());
    }
}
