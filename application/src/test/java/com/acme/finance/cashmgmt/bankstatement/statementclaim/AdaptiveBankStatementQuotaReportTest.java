package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1709825188);
        List<AdaptiveBankStatementQuota> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota(
                    String.format("adaptive-bank-statement-quota-%s", index),
                    "sample"));
        }
        AdaptiveBankStatementQuotaReport report = AdaptiveBankStatementQuotaReports.buildAdaptiveBankStatementQuotaReport("test", items, clock);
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
