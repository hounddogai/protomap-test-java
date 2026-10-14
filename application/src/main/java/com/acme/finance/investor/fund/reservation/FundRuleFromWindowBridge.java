package com.acme.finance.investor.fund.reservation;

import com.acme.finance.investor.capitalcall.agreement.CapitalCallWindow;
import com.acme.finance.investor.capitalcall.agreement.ManualCapitalCallMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundRuleFromWindowBridge {
    private FundRuleFromWindowBridge() {}

    public static Map<String, Double> summarizeCapitalCallWindowsForRule(List<CapitalCallWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FundRule> deriveFundRulesFromWindow(List<CapitalCallWindow> items) {
        List<FundRule> out = new ArrayList<>();
        for (CapitalCallWindow item : items) {
            FundRule derived = FundRules.newFundRule(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectFundRule(FundRule item) {
        return ManualCapitalCallMappingPolicies.classifyManualCapitalCallMapping(item.adjustedLoad());
    }
}
