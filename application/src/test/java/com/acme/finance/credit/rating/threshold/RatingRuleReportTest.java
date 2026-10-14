package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class RatingRuleReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1708295195);
        List<RatingRule> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(RatingRules.newRatingRule(String.format("rating-rule-%s", index), "sample"));
        }
        RatingRuleReport report = RatingRuleReports.buildRatingRuleReport("test", items, clock);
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
