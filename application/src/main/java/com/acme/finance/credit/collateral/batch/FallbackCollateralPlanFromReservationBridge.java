package com.acme.finance.credit.collateral.batch;

import com.acme.finance.credit.exposure.reservation.ExposureReservation;
import com.acme.finance.credit.exposure.reservation.ExposureReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackCollateralPlanFromReservationBridge {
    private FallbackCollateralPlanFromReservationBridge() {}

    public static Map<String, Double> summarizeExposureReservationsForPlan(List<ExposureReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackCollateralPlan> deriveFallbackCollateralPlansFromReservation(List<ExposureReservation> items) {
        List<FallbackCollateralPlan> out = new ArrayList<>();
        for (ExposureReservation item : items) {
            FallbackCollateralPlan derived = FallbackCollateralPlans.newFallbackCollateralPlan(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyFallbackCollateralPlan(FallbackCollateralPlan item) {
        return ExposureReservationPolicies.exposureReservationBucket(item.weightedLoad());
    }
}
