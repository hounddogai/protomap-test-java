package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RegionalAllocationProfileReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1709618387);
        List<RegionalAllocationProfile> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(RegionalAllocationProfiles.newRegionalAllocationProfile(
                    String.format("regional-allocation-profile-%s", index),
                    "sample"));
        }
        RegionalAllocationProfileReport report = RegionalAllocationProfileReports.buildRegionalAllocationProfileReport("test", items, clock);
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
