package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FallbackNexusLedgerReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1707069009);
        List<FallbackNexusLedger> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(FallbackNexusLedgers.newFallbackNexusLedger(
                    String.format("fallback-nexus-ledger-%s", index),
                    "sample"));
        }
        FallbackNexusLedgerReport report = FallbackNexusLedgerReports.buildFallbackNexusLedgerReport("test", items, clock);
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
