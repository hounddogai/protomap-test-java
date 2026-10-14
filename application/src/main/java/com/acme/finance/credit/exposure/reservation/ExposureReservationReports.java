package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureReservationReports {
    private ExposureReservationReports() {}

    public static ExposureReservationReport buildExposureReservationReport(String title, List<ExposureReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureReservationReport(title, totals, counts, clock.now());
    }
}
