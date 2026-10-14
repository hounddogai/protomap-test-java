package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverDigestReports {
    private DriverDigestReports() {}

    public static DriverDigestReport buildDriverDigestReport(String title, List<DriverDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DriverDigest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DriverDigestReport(title, totals, counts, clock.now());
    }
}
