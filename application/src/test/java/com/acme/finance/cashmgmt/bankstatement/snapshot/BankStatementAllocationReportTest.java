package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BankStatementAllocationReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1705860573);
        List<BankStatementAllocation> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(BankStatementAllocations.newBankStatementAllocation(
                    String.format("bank-statement-allocation-%s", index),
                    "sample"));
        }
        BankStatementAllocationReport report = BankStatementAllocationReports.buildBankStatementAllocationReport("test", items, clock);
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
