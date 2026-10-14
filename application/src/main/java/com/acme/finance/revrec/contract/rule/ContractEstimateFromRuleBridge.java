package com.acme.finance.revrec.contract.rule;

import com.acme.finance.revrec.schedule.defaultschedulenotice.SeasonalScheduleNoticePolicies;
import com.acme.finance.revrec.schedule.defaultschedulenotice.SeasonalScheduleRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractEstimateFromRuleBridge {
    private ContractEstimateFromRuleBridge() {}

    public static Map<String, Double> summarizeSeasonalScheduleRulesForEstimate(List<SeasonalScheduleRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalScheduleRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ContractEstimate> deriveContractEstimatesFromRule(List<SeasonalScheduleRule> items) {
        List<ContractEstimate> out = new ArrayList<>();
        for (SeasonalScheduleRule item : items) {
            ContractEstimate derived = ContractEstimates.newContractEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileContractEstimate(ContractEstimate item) {
        return SeasonalScheduleNoticePolicies.seasonalScheduleNoticeWeight(7, true);
    }
}
