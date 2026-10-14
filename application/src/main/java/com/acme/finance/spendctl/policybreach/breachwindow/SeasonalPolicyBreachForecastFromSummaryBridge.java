package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.spendctl.approvalchain.summary.GlobalApprovalChainAdjustmentPolicies;
import com.acme.finance.spendctl.approvalchain.summary.StrictApprovalChainSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalPolicyBreachForecastFromSummaryBridge {
    private SeasonalPolicyBreachForecastFromSummaryBridge() {}

    public static Map<String, Double> summarizeStrictApprovalChainSummariesForForecast(List<StrictApprovalChainSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictApprovalChainSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalPolicyBreachForecast> deriveSeasonalPolicyBreachForecastsFromSummary(List<StrictApprovalChainSummary> items) {
        List<SeasonalPolicyBreachForecast> out = new ArrayList<>();
        for (StrictApprovalChainSummary item : items) {
            SeasonalPolicyBreachForecast derived = SeasonalPolicyBreachForecasts.newSeasonalPolicyBreachForecast(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateSeasonalPolicyBreachForecast(SeasonalPolicyBreachForecast item) {
        return GlobalApprovalChainAdjustmentPolicies.classifyGlobalApprovalChainAdjustment(item.projectedValue());
    }
}
