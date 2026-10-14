package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientContractReservationReports {
    private LenientContractReservationReports() {}

    public static LenientContractReservationReport buildLenientContractReservationReport(String title, List<LenientContractReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientContractReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientContractReservationReport(title, totals, counts, clock.now());
    }
}
