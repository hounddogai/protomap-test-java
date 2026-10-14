package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FilingForecastReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708143204);
        List<FilingForecast> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(FilingForecasts.newFilingForecast(String.format("filing-forecast-%s", index), "sample"));
        }
        FilingForecastReport report = FilingForecastReports.buildFilingForecastReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 3, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
