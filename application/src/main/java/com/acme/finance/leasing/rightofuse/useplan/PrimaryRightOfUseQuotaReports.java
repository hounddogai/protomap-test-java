package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseQuotaReports {
    private PrimaryRightOfUseQuotaReports() {}

    public static PrimaryRightOfUseQuotaReport buildPrimaryRightOfUseQuotaReport(String title, List<PrimaryRightOfUseQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryRightOfUseQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryRightOfUseQuotaReport(title, totals, counts, clock.now());
    }
}
