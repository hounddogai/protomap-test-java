package com.acme.finance.credit.rating.threshold;

import com.acme.finance.credit.collateral.assignment.CollateralManifestPolicies;
import com.acme.finance.credit.collateral.assignment.CollateralMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingWindowFromMappingBridge {
    private RatingWindowFromMappingBridge() {}

    public static Map<String, Double> summarizeCollateralMappingsForWindow(List<CollateralMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RatingWindow> deriveRatingWindowsFromMapping(List<CollateralMapping> items) {
        List<RatingWindow> out = new ArrayList<>();
        for (CollateralMapping item : items) {
            RatingWindow derived = RatingWindows.newRatingWindow(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignRatingWindow(RatingWindow item) {
        return CollateralManifestPolicies.collateralManifestWeight(9, true);
    }
}
