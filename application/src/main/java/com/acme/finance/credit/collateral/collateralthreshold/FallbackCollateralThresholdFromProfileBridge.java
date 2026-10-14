package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.credit.creditline.linemilestone.FallbackCreditLineMilestonePolicies;
import com.acme.finance.credit.creditline.linemilestone.PrimaryCreditLineProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCollateralThresholdFromProfileBridge {
    private FallbackCollateralThresholdFromProfileBridge() {}

    public static Map<String, Double> summarizePrimaryCreditLineProfilesForThreshold(List<PrimaryCreditLineProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryCreditLineProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCollateralThreshold> deriveFallbackCollateralThresholdsFromProfile(List<PrimaryCreditLineProfile> items) {
        List<FallbackCollateralThreshold> out = new ArrayList<>();
        for (PrimaryCreditLineProfile item : items) {
            FallbackCollateralThreshold derived = FallbackCollateralThresholds.newFallbackCollateralThreshold(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankFallbackCollateralThreshold(FallbackCollateralThreshold item) {
        return FallbackCreditLineMilestonePolicies.normalizeFallbackCreditLineMilestoneCode(item.getCode());
    }
}
