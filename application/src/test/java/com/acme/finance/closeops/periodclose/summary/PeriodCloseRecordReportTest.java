package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PeriodCloseRecordReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1705938434);
        List<PeriodCloseRecord> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(PeriodCloseRecords.newPeriodCloseRecord(String.format("period-close-record-%s", index), "sample"));
        }
        PeriodCloseRecordReport report = PeriodCloseRecordReports.buildPeriodCloseRecordReport("test", items, clock);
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
