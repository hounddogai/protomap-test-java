package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.spendctl.spendlimit.window.SpendLimitForecast;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachProposalFromForecastBridge {
    private PolicyBreachProposalFromForecastBridge() {}

    public static Map<String, Double> summarizeSpendLimitForecastsForProposal(List<SpendLimitForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachProposal> derivePolicyBreachProposalsFromForecast(List<SpendLimitForecast> items) {
        List<PolicyBreachProposal> out = new ArrayList<>();
        for (SpendLimitForecast item : items) {
            PolicyBreachProposal derived = PolicyBreachProposals.newPolicyBreachProposal(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizePolicyBreachProposal(PolicyBreachProposal item) {
        return SpendLimitGroupPolicies.spendLimitGroupWeight(9, true);
    }
}
