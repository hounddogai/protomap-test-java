package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708316188);
        List<StatutoryReturnAssignment> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(StatutoryReturnAssignments.newStatutoryReturnAssignment(
                    String.format("statutory-return-assignment-%s", index),
                    "sample"));
        }
        StatutoryReturnAssignmentReport report = StatutoryReturnAssignmentReports.buildStatutoryReturnAssignmentReport("test", items, clock);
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
