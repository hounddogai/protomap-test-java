package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingSubmissionReservationReports {
    private RollingSubmissionReservationReports() {}

    public static RollingSubmissionReservationReport buildRollingSubmissionReservationReport(String title, List<RollingSubmissionReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingSubmissionReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingSubmissionReservationReport(title, totals, counts, clock.now());
    }
}
