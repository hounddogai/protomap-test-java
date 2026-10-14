package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.regreport.validation.claim.ScheduledValidationClaimPolicies;
import com.acme.finance.regreport.validation.claim.ValidationAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledFilingProfileFromAdjustmentBridge {
    private ScheduledFilingProfileFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeValidationAdjustmentsForProfile(List<ValidationAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledFilingProfile> deriveScheduledFilingProfilesFromAdjustment(List<ValidationAdjustment> items) {
        List<ScheduledFilingProfile> out = new ArrayList<>();
        for (ValidationAdjustment item : items) {
            ScheduledFilingProfile derived = ScheduledFilingProfiles.newScheduledFilingProfile(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScheduledFilingProfile(ScheduledFilingProfile item) {
        return ScheduledValidationClaimPolicies.classifyScheduledValidationClaim(item.adjustedTotal());
    }
}
