package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseAssignmentReports {
    private RightOfUseAssignmentReports() {}

    public static RightOfUseAssignmentReport buildRightOfUseAssignmentReport(String title, List<RightOfUseAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RightOfUseAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RightOfUseAssignmentReport(title, totals, counts, clock.now());
    }
}
