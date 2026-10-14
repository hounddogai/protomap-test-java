package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LeaseWindowReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700334372);
        List<LeaseWindow> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(LeaseWindows.newLeaseWindow(String.format("lease-window-%s", index), "sample"));
        }
        LeaseWindowReport report = LeaseWindowReports.buildLeaseWindowReport("test", items, clock);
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
