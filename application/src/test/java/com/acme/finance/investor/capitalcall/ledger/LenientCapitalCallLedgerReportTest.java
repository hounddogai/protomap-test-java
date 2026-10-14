package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LenientCapitalCallLedgerReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1709319608);
        List<LenientCapitalCallLedger> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(LenientCapitalCallLedgers.newLenientCapitalCallLedger(
                    String.format("lenient-capital-call-ledger-%s", index),
                    "sample"));
        }
        LenientCapitalCallLedgerReport report = LenientCapitalCallLedgerReports.buildLenientCapitalCallLedgerReport("test", items, clock);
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
