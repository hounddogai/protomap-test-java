package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualRightOfUseAssignmentReports {
    private ManualRightOfUseAssignmentReports() {}

    public static ManualRightOfUseAssignmentReport buildManualRightOfUseAssignmentReport(String title, List<ManualRightOfUseAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualRightOfUseAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualRightOfUseAssignmentReport(title, totals, counts, clock.now());
    }
}
