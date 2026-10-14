package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredStatutoryReturnVarianceReports {
    private TieredStatutoryReturnVarianceReports() {}

    public static TieredStatutoryReturnVarianceReport buildTieredStatutoryReturnVarianceReport(String title, List<TieredStatutoryReturnVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredStatutoryReturnVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredStatutoryReturnVarianceReport(title, totals, counts, clock.now());
    }
}
