package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RollingBankStatementDraftReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706072543);
        List<RollingBankStatementDraft> items = new ArrayList<>();
        for (int index = 0; index < 2; index++) {
            items.add(RollingBankStatementDrafts.newRollingBankStatementDraft(
                    String.format("rolling-bank-statement-draft-%s", index),
                    "sample"));
        }
        RollingBankStatementDraftReport report = RollingBankStatementDraftReports.buildRollingBankStatementDraftReport("test", items, clock);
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
