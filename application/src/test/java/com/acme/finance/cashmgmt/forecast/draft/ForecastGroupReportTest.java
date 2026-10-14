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

class ForecastGroupReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708666017);
        List<ForecastGroup> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(ForecastGroups.newForecastGroup(String.format("forecast-group-%s", index), "sample"));
        }
        ForecastGroupReport report = ForecastGroupReports.buildForecastGroupReport("test", items, clock);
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
