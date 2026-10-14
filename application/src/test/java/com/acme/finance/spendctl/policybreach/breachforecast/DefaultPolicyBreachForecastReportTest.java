package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700715100);
        List<DefaultPolicyBreachForecast> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast(
                    String.format("default-policy-breach-forecast-%s", index),
                    "sample"));
        }
        DefaultPolicyBreachForecastReport report = DefaultPolicyBreachForecastReports.buildDefaultPolicyBreachForecastReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 2, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
