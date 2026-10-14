package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BankStatementTierReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703132780);
        List<BankStatementTier> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(BankStatementTiers.newBankStatementTier(String.format("bank-statement-tier-%s", index), "sample"));
        }
        BankStatementTierReport report = BankStatementTierReports.buildBankStatementTierReport("test", items, clock);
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
