package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.leasing.remeasurement.agreement.RemeasurementAgreementPolicies;
import com.acme.finance.leasing.remeasurement.agreement.RemeasurementBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultLeaseTargetFromBaselineBridge {
    private DefaultLeaseTargetFromBaselineBridge() {}

    public static Map<String, Double> summarizeRemeasurementBaselinesForTarget(List<RemeasurementBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultLeaseTarget> deriveDefaultLeaseTargetsFromBaseline(List<RemeasurementBaseline> items) {
        List<DefaultLeaseTarget> out = new ArrayList<>();
        for (RemeasurementBaseline item : items) {
            DefaultLeaseTarget derived = DefaultLeaseTargets.newDefaultLeaseTarget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveDefaultLeaseTarget(DefaultLeaseTarget item) {
        return RemeasurementAgreementPolicies.remeasurementAgreementBucket(item.effectiveTotal());
    }
}
