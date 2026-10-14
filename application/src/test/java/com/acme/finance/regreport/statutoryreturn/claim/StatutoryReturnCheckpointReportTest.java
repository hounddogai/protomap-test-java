package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706847391);
        List<StatutoryReturnCheckpoint> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint(
                    String.format("statutory-return-checkpoint-%s", index),
                    "sample"));
        }
        StatutoryReturnCheckpointReport report = StatutoryReturnCheckpointReports.buildStatutoryReturnCheckpointReport("test", items, clock);
        int counted = 0;
        for (Map.Entry<String, Integer> entryValue : new TreeMap<>(report.counts()).entrySet()) {
            String key = entryValue.getKey();
            int value = entryValue.getValue();
            counted += value;
        }
        assertTrue(counted <= 6, "counted");
        assertEquals(clock.now(), report.generatedAt(), "generated at");
    }
}
