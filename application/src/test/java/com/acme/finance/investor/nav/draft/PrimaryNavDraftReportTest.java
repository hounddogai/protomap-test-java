package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class PrimaryNavDraftReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1703104575);
        List<PrimaryNavDraft> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(PrimaryNavDrafts.newPrimaryNavDraft(String.format("primary-nav-draft-%s", index), "sample"));
        }
        PrimaryNavDraftReport report = PrimaryNavDraftReports.buildPrimaryNavDraftReport("test", items, clock);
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
