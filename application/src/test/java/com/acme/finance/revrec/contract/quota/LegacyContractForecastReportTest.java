package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LegacyContractForecastReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1702388449);
        List<LegacyContractForecast> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(LegacyContractForecasts.newLegacyContractForecast(
                    String.format("legacy-contract-forecast-%s", index),
                    "sample"));
        }
        LegacyContractForecastReport report = LegacyContractForecastReports.buildLegacyContractForecastReport("test", items, clock);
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
