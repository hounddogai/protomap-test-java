package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.credit.rating.ratingwindow.LenientRatingWindow;
import com.acme.finance.credit.rating.ratingwindow.RatingSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingCollateralThresholdFromWindowBridge {
    private PendingCollateralThresholdFromWindowBridge() {}

    public static Map<String, Double> summarizeLenientRatingWindowsForThreshold(List<LenientRatingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientRatingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingCollateralThreshold> derivePendingCollateralThresholdsFromWindow(List<LenientRatingWindow> items) {
        List<PendingCollateralThreshold> out = new ArrayList<>();
        for (LenientRatingWindow item : items) {
            PendingCollateralThreshold derived = PendingCollateralThresholds.newPendingCollateralThreshold(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankPendingCollateralThreshold(PendingCollateralThreshold item) {
        return RatingSchedulePolicies.classifyRatingSchedule(item.effectiveTotal());
    }
}
