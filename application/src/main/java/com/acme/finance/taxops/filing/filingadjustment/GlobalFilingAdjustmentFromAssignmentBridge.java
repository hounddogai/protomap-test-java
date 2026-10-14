package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.taxops.provision.request.RollingProvisionAssignment;
import com.acme.finance.taxops.provision.request.RollingProvisionAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalFilingAdjustmentFromAssignmentBridge {
    private GlobalFilingAdjustmentFromAssignmentBridge() {}

    public static Map<String, Double> summarizeRollingProvisionAssignmentsForAdjustment(List<RollingProvisionAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingProvisionAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalFilingAdjustment> deriveGlobalFilingAdjustmentsFromAssignment(List<RollingProvisionAssignment> items) {
        List<GlobalFilingAdjustment> out = new ArrayList<>();
        for (RollingProvisionAssignment item : items) {
            GlobalFilingAdjustment derived = GlobalFilingAdjustments.newGlobalFilingAdjustment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreGlobalFilingAdjustment(GlobalFilingAdjustment item) {
        return RollingProvisionAssignmentPolicies.rollingProvisionAssignmentWeight(2, true);
    }
}
