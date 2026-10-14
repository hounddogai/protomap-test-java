package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.credit.covenant.threshold.StrictCovenantThreshold;
import com.acme.finance.credit.covenant.threshold.StrictCovenantThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureReservationFromThresholdBridge {
    private ExposureReservationFromThresholdBridge() {}

    public static Map<String, Double> summarizeStrictCovenantThresholdsForReservation(List<StrictCovenantThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictCovenantThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureReservation> deriveExposureReservationsFromThreshold(List<StrictCovenantThreshold> items) {
        List<ExposureReservation> out = new ArrayList<>();
        for (StrictCovenantThreshold item : items) {
            ExposureReservation derived = ExposureReservations.newExposureReservation(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeExposureReservation(ExposureReservation item) {
        return StrictCovenantThresholdPolicies.classifyStrictCovenantThreshold(item.measuredValue());
    }
}
