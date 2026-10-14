package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.credit.exposure.exposuresegment.ExposureTarget;
import com.acme.finance.credit.exposure.exposuresegment.RollingExposureSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalExposureReservationFromTargetBridge {
    private SeasonalExposureReservationFromTargetBridge() {}

    public static Map<String, Double> summarizeExposureTargetsForReservation(List<ExposureTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ExposureTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalExposureReservation> deriveSeasonalExposureReservationsFromTarget(List<ExposureTarget> items) {
        List<SeasonalExposureReservation> out = new ArrayList<>();
        for (ExposureTarget item : items) {
            SeasonalExposureReservation derived = SeasonalExposureReservations.newSeasonalExposureReservation(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeSeasonalExposureReservation(SeasonalExposureReservation item) {
        return RollingExposureSegmentPolicies.normalizeRollingExposureSegmentCode(item.getCode());
    }
}
