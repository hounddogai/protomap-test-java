package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.credit.covenant.metric.CovenantRule;
import com.acme.finance.credit.covenant.metric.CovenantRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CovenantRequestFromRuleBridge {
    private CovenantRequestFromRuleBridge() {}

    public static Map<String, Double> summarizeCovenantRulesForRequest(List<CovenantRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CovenantRequest> deriveCovenantRequestsFromRule(List<CovenantRule> items) {
        List<CovenantRequest> out = new ArrayList<>();
        for (CovenantRule item : items) {
            CovenantRequest derived = CovenantRequests.newCovenantRequest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCovenantRequest(CovenantRequest item) {
        return CovenantRulePolicies.classifyCovenantRule(item.measuredValue());
    }
}
