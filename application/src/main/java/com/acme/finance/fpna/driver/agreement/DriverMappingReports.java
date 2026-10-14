package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverMappingReports {
    private DriverMappingReports() {}

    public static DriverMappingReport buildDriverMappingReport(String title, List<DriverMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DriverMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DriverMappingReport(title, totals, counts, clock.now());
    }
}
