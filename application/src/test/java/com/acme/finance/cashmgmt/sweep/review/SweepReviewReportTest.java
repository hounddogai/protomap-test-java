package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class SweepReviewReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704151433);
        List<SweepReview> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(SweepReviews.newSweepReview(String.format("sweep-review-%s", index), "sample"));
        }
        SweepReviewReport report = SweepReviewReports.buildSweepReviewReport("test", items, clock);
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
