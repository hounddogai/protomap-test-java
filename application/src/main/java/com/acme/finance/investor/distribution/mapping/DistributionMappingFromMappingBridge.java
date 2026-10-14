package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.investor.fund.preference.FundRequestPolicies;
import com.acme.finance.investor.fund.preference.ManualFundMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionMappingFromMappingBridge {
    private DistributionMappingFromMappingBridge() {}

    public static Map<String, Double> summarizeManualFundMappingsForMapping(List<ManualFundMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualFundMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionMapping> deriveDistributionMappingsFromMapping(List<ManualFundMapping> items) {
        List<DistributionMapping> out = new ArrayList<>();
        for (ManualFundMapping item : items) {
            DistributionMapping derived = DistributionMappings.newDistributionMapping(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyDistributionMappingExtra(DistributionMapping item) {
        return FundRequestPolicies.fundRequestBucket(item.adjustedTotal());
    }
}
