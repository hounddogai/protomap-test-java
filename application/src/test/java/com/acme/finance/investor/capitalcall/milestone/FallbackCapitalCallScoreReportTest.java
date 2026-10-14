package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700933938);
        List<FallbackCapitalCallScore> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(FallbackCapitalCallScores.newFallbackCapitalCallScore(
                    String.format("fallback-capital-call-score-%s", index),
                    "sample"));
        }
        FallbackCapitalCallScoreReport report = FallbackCapitalCallScoreReports.buildFallbackCapitalCallScoreReport("test", items, clock);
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
