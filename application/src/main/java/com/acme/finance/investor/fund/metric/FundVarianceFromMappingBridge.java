package com.acme.finance.investor.fund.metric;

import com.acme.finance.investor.capitalcall.tier.CapitalCallMapping;
import com.acme.finance.investor.capitalcall.tier.CapitalCallMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundVarianceFromMappingBridge {
    private FundVarianceFromMappingBridge() {}

    public static Map<String, Double> summarizeCapitalCallMappingsForVariance(List<CapitalCallMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FundVariance> deriveFundVariancesFromMapping(List<CapitalCallMapping> items) {
        List<FundVariance> out = new ArrayList<>();
        for (CapitalCallMapping item : items) {
            FundVariance derived = FundVariances.newFundVariance(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeFundVariance(FundVariance item) {
        return CapitalCallMappingPolicies.capitalCallMappingWeight(1, true);
    }
}
