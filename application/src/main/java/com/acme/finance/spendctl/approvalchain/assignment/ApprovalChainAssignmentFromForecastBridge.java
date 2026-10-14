package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.spendctl.spendlimit.window.SpendLimitForecast;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainAssignmentFromForecastBridge {
    private ApprovalChainAssignmentFromForecastBridge() {}

    public static Map<String, Double> summarizeSpendLimitForecastsForAssignment(List<SpendLimitForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainAssignment> deriveApprovalChainAssignmentsFromForecast(List<SpendLimitForecast> items) {
        List<ApprovalChainAssignment> out = new ArrayList<>();
        for (SpendLimitForecast item : items) {
            ApprovalChainAssignment derived = ApprovalChainAssignments.newApprovalChainAssignment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitApprovalChainAssignment(ApprovalChainAssignment item) {
        return SpendLimitGroupPolicies.classifySpendLimitGroup(item.measuredValue());
    }
}
