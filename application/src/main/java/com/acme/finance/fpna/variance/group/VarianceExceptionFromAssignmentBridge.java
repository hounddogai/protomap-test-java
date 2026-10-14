package com.acme.finance.fpna.variance.group;

import com.acme.finance.fpna.scenario.rollup.ScenarioAssignment;
import com.acme.finance.fpna.scenario.rollup.ScenarioExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceExceptionFromAssignmentBridge {
    private VarianceExceptionFromAssignmentBridge() {}

    public static Map<String, Double> summarizeScenarioAssignmentsForException(List<ScenarioAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScenarioAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceException> deriveVarianceExceptionsFromAssignment(List<ScenarioAssignment> items) {
        List<VarianceException> out = new ArrayList<>();
        for (ScenarioAssignment item : items) {
            VarianceException derived = VarianceExceptions.newVarianceException(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreVarianceException(VarianceException item) {
        return ScenarioExceptionPolicies.scenarioExceptionBucket(item.projectedValue());
    }
}
