package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyAccrualNoticeReports {
    private LegacyAccrualNoticeReports() {}

    public static LegacyAccrualNoticeReport buildLegacyAccrualNoticeReport(String title, List<LegacyAccrualNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyAccrualNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyAccrualNoticeReport(title, totals, counts, clock.now());
    }
}
