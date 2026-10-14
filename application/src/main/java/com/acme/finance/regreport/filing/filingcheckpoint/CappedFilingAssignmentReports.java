package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedFilingAssignmentReports {
    private CappedFilingAssignmentReports() {}

    public static CappedFilingAssignmentReport buildCappedFilingAssignmentReport(String title, List<CappedFilingAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedFilingAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedFilingAssignmentReport(title, totals, counts, clock.now());
    }
}
