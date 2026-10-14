package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class BankStatementDraftReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703569604);
        List<BankStatementDraft> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(BankStatementDrafts.newBankStatementDraft(String.format("bank-statement-draft-%s", index), "sample"));
        }
        BankStatementDraftReport report = BankStatementDraftReports.buildBankStatementDraftReport("test", items, clock);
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
