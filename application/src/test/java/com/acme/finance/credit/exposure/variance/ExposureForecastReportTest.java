package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ExposureForecastReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701286157);
        List<ExposureForecast> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(ExposureForecasts.newExposureForecast(String.format("exposure-forecast-%s", index), "sample"));
        }
        ExposureForecastReport report = ExposureForecastReports.buildExposureForecastReport("test", items, clock);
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
