package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.spendctl.policybreach.breachforecast.PolicyBreachNotice;
import com.acme.finance.spendctl.policybreach.breachforecast.PolicyBreachProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachRequestFromNoticeBridge {
    private PolicyBreachRequestFromNoticeBridge() {}

    public static Map<String, Double> summarizePolicyBreachNoticesForRequest(List<PolicyBreachNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachRequest> derivePolicyBreachRequestsFromNotice(List<PolicyBreachNotice> items) {
        List<PolicyBreachRequest> out = new ArrayList<>();
        for (PolicyBreachNotice item : items) {
            PolicyBreachRequest derived = PolicyBreachRequests.newPolicyBreachRequest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planPolicyBreachRequest(PolicyBreachRequest item) {
        return PolicyBreachProfilePolicies.policyBreachProfileBucket(item.adjustedExposure());
    }
}
