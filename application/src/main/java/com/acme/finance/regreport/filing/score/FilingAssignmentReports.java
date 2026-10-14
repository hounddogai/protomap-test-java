package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingAssignmentReports {
    private FilingAssignmentReports() {}

    public static FilingAssignmentReport buildFilingAssignmentReport(String title, List<FilingAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingAssignmentReport(title, totals, counts, clock.now());
    }
}
