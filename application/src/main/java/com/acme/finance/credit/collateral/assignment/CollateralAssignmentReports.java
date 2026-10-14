package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralAssignmentReports {
    private CollateralAssignmentReports() {}

    public static CollateralAssignmentReport buildCollateralAssignmentReport(String title, List<CollateralAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CollateralAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CollateralAssignmentReport(title, totals, counts, clock.now());
    }
}
