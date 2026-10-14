package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCashPositionManifestReports {
    private TieredCashPositionManifestReports() {}

    public static TieredCashPositionManifestReport buildTieredCashPositionManifestReport(String title, List<TieredCashPositionManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredCashPositionManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredCashPositionManifestReport(title, totals, counts, clock.now());
    }
}
