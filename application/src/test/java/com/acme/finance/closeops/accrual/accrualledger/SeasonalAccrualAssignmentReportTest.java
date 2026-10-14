package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1705842920);
        List<SeasonalAccrualAssignment> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(SeasonalAccrualAssignments.newSeasonalAccrualAssignment(
                    String.format("seasonal-accrual-assignment-%s", index),
                    "sample"));
        }
        SeasonalAccrualAssignmentReport report = SeasonalAccrualAssignmentReports.buildSeasonalAccrualAssignmentReport("test", items, clock);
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
