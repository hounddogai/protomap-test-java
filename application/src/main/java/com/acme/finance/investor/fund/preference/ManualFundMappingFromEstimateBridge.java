package com.acme.finance.investor.fund.preference;

import com.acme.finance.investor.distribution.distributionmanifest.DistributionQuotaPolicies;
import com.acme.finance.investor.distribution.distributionmanifest.LegacyDistributionEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualFundMappingFromEstimateBridge {
    private ManualFundMappingFromEstimateBridge() {}

    public static Map<String, Double> summarizeLegacyDistributionEstimatesForMapping(List<LegacyDistributionEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyDistributionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualFundMapping> deriveManualFundMappingsFromEstimate(List<LegacyDistributionEstimate> items) {
        List<ManualFundMapping> out = new ArrayList<>();
        for (LegacyDistributionEstimate item : items) {
            ManualFundMapping derived = ManualFundMappings.newManualFundMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignManualFundMapping(ManualFundMapping item) {
        return DistributionQuotaPolicies.distributionQuotaWeight(7, true);
    }
}
