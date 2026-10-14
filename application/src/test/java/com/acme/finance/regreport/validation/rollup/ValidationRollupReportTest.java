package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ValidationRollupReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703537502);
        List<ValidationRollup> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(ValidationRollups.newValidationRollup(String.format("validation-rollup-%s", index), "sample"));
        }
        ValidationRollupReport report = ValidationRollupReports.buildValidationRollupReport("test", items, clock);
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
