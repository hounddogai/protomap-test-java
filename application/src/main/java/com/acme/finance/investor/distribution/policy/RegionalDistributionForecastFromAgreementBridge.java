package com.acme.finance.investor.distribution.policy;

import com.acme.finance.investor.capitalcall.claim.CapitalCallClaimPolicies;
import com.acme.finance.investor.capitalcall.claim.ManualCapitalCallAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalDistributionForecastFromAgreementBridge {
    private RegionalDistributionForecastFromAgreementBridge() {}

    public static Map<String, Double> summarizeManualCapitalCallAgreementsForForecast(List<ManualCapitalCallAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualCapitalCallAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalDistributionForecast> deriveRegionalDistributionForecastsFromAgreement(List<ManualCapitalCallAgreement> items) {
        List<RegionalDistributionForecast> out = new ArrayList<>();
        for (ManualCapitalCallAgreement item : items) {
            RegionalDistributionForecast derived = RegionalDistributionForecasts.newRegionalDistributionForecast(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankRegionalDistributionForecast(RegionalDistributionForecast item) {
        return CapitalCallClaimPolicies.classifyCapitalCallClaim(item.weightedExposure());
    }
}
