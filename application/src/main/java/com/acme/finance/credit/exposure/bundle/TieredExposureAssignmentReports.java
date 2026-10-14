package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredExposureAssignmentReports {
    private TieredExposureAssignmentReports() {}

    public static TieredExposureAssignmentReport buildTieredExposureAssignmentReport(String title, List<TieredExposureAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredExposureAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredExposureAssignmentReport(title, totals, counts, clock.now());
    }
}
