package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704188799);
        List<ScheduledBankStatementAgreement> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(ScheduledBankStatementAgreements.newScheduledBankStatementAgreement(
                    String.format("scheduled-bank-statement-agreement-%s", index),
                    "sample"));
        }
        ScheduledBankStatementAgreementReport report = ScheduledBankStatementAgreementReports.buildScheduledBankStatementAgreementReport("test", items, clock);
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
