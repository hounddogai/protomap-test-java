package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.leasing.remeasurement.remeasurementsummary.RemeasurementDraftPolicies;
import com.acme.finance.leasing.remeasurement.remeasurementsummary.RollingRemeasurementSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalAmortizationProfileFromSummaryBridge {
    private RegionalAmortizationProfileFromSummaryBridge() {}

    public static Map<String, Double> summarizeRollingRemeasurementSummariesForProfile(List<RollingRemeasurementSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingRemeasurementSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalAmortizationProfile> deriveRegionalAmortizationProfilesFromSummary(List<RollingRemeasurementSummary> items) {
        List<RegionalAmortizationProfile> out = new ArrayList<>();
        for (RollingRemeasurementSummary item : items) {
            RegionalAmortizationProfile derived = RegionalAmortizationProfiles.newRegionalAmortizationProfile(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleRegionalAmortizationProfile(RegionalAmortizationProfile item) {
        return RemeasurementDraftPolicies.classifyRemeasurementDraft(item.netTotal());
    }
}
