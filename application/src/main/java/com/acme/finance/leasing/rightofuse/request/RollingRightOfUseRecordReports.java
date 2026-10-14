package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingRightOfUseRecordReports {
    private RollingRightOfUseRecordReports() {}

    public static RollingRightOfUseRecordReport buildRollingRightOfUseRecordReport(String title, List<RollingRightOfUseRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingRightOfUseRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingRightOfUseRecordReport(title, totals, counts, clock.now());
    }
}
