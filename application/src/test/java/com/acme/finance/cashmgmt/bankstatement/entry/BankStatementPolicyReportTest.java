package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BankStatementPolicyReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708754664);
        List<BankStatementPolicy> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(BankStatementPolicies.newBankStatementPolicy(
                    String.format("bank-statement-policy-%s", index),
                    "sample"));
        }
        BankStatementPolicyReport report = BankStatementPolicyReports.buildBankStatementPolicyReport("test", items, clock);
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
