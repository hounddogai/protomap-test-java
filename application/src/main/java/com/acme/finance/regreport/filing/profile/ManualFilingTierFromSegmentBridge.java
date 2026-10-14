package com.acme.finance.regreport.filing.profile;

import com.acme.finance.regreport.validation.digest.RollingValidationSegment;
import com.acme.finance.regreport.validation.digest.ValidationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualFilingTierFromSegmentBridge {
    private ManualFilingTierFromSegmentBridge() {}

    public static Map<String, Double> summarizeRollingValidationSegmentsForTier(List<RollingValidationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingValidationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ManualFilingTier> deriveManualFilingTiersFromSegment(List<RollingValidationSegment> items) {
        List<ManualFilingTier> out = new ArrayList<>();
        for (RollingValidationSegment item : items) {
            ManualFilingTier derived = ManualFilingTiers.newManualFilingTier(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeManualFilingTier(ManualFilingTier item) {
        return ValidationPreferencePolicies.classifyValidationPreference(item.adjustedExposure());
    }
}
