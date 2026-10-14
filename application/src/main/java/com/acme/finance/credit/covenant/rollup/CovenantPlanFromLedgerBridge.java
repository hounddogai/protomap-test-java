package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.credit.covenant.target.CovenantLedger;
import com.acme.finance.credit.covenant.target.CovenantLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantPlanFromLedgerBridge {
    private CovenantPlanFromLedgerBridge() {}

    public static Map<String, Double> summarizeCovenantLedgersForPlan(List<CovenantLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantPlan> deriveCovenantPlansFromLedger(List<CovenantLedger> items) {
        List<CovenantPlan> out = new ArrayList<>();
        for (CovenantLedger item : items) {
            CovenantPlan derived = CovenantPlans.newCovenantPlan(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankCovenantPlan(CovenantPlan item) {
        return CovenantLedgerPolicies.classifyCovenantLedger(item.measuredValue());
    }
}
