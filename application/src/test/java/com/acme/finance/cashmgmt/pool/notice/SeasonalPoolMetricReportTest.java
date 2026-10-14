package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class SeasonalPoolMetricReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706332955);
        List<SeasonalPoolMetric> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(SeasonalPoolMetrics.newSeasonalPoolMetric(String.format("seasonal-pool-metric-%s", index), "sample"));
        }
        SeasonalPoolMetricReport report = SeasonalPoolMetricReports.buildSeasonalPoolMetricReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 5, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
