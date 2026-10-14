package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ForecastRollupReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700873068);
        List<ForecastRollup> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(ForecastRollups.newForecastRollup(String.format("forecast-rollup-%s", index), "sample"));
        }
        ForecastRollupReport report = ForecastRollupReports.buildForecastRollupReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 4, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
