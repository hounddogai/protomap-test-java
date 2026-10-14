package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalRenewalNoticeReports {
    private RegionalRenewalNoticeReports() {}

    public static RegionalRenewalNoticeReport buildRegionalRenewalNoticeReport(String title, List<RegionalRenewalNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalRenewalNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalRenewalNoticeReport(title, totals, counts, clock.now());
    }
}
