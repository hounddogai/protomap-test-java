package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceCheckpointReports {
    private StandalonePriceCheckpointReports() {}

    public static StandalonePriceCheckpointReport buildStandalonePriceCheckpointReport(String title, List<StandalonePriceCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceCheckpointReport(title, totals, counts, clock.now());
    }
}
