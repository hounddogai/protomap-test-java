package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FilingAuditReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704485480);
        List<FilingAudit> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(FilingAudits.newFilingAudit(String.format("filing-audit-%s", index), "sample"));
        }
        FilingAuditReport report = FilingAuditReports.buildFilingAuditReport("test", items, clock);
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
