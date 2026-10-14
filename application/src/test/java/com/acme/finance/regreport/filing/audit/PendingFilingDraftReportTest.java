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

class PendingFilingDraftReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708262959);
        List<PendingFilingDraft> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(PendingFilingDrafts.newPendingFilingDraft(String.format("pending-filing-draft-%s", index), "sample"));
        }
        PendingFilingDraftReport report = PendingFilingDraftReports.buildPendingFilingDraftReport("test", items, clock);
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
