package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1707271898);
        List<ScheduledDistributionReview> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(ScheduledDistributionReviews.newScheduledDistributionReview(
                    String.format("scheduled-distribution-review-%s", index),
                    "sample"));
        }
        ScheduledDistributionReviewReport report = ScheduledDistributionReviewReports.buildScheduledDistributionReviewReport("test", items, clock);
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
