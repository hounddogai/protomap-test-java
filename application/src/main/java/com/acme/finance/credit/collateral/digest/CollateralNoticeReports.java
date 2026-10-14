package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CollateralNoticeReports {
    private CollateralNoticeReports() {}

    public static CollateralNoticeReport buildCollateralNoticeReport(String title, List<CollateralNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CollateralNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CollateralNoticeReport(title, totals, counts, clock.now());
    }
}
