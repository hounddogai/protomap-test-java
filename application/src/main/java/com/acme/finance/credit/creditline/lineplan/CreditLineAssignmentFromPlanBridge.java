package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.credit.creditline.plan.CreditLinePlan;
import com.acme.finance.credit.creditline.plan.CreditLineProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineAssignmentFromPlanBridge {
    private CreditLineAssignmentFromPlanBridge() {}

    public static Map<String, Double> summarizeCreditLinePlansForAssignment(List<CreditLinePlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLinePlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineAssignment> deriveCreditLineAssignmentsFromPlan(List<CreditLinePlan> items) {
        List<CreditLineAssignment> out = new ArrayList<>();
        for (CreditLinePlan item : items) {
            CreditLineAssignment derived = CreditLineAssignments.newCreditLineAssignment(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateCreditLineAssignment(CreditLineAssignment item) {
        return CreditLineProfilePolicies.classifyCreditLineProfile(item.adjustedLoad());
    }
}
