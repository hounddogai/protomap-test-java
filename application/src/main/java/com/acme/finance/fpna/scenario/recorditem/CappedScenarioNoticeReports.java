package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedScenarioNoticeReports {
    private CappedScenarioNoticeReports() {}

    public static CappedScenarioNoticeReport buildCappedScenarioNoticeReport(String title, List<CappedScenarioNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedScenarioNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedScenarioNoticeReport(title, totals, counts, clock.now());
    }
}
