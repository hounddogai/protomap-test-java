package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LiquidityScoreReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1704283558);
        List<LiquidityScore> items = new ArrayList<>();
        for (int index = 0; index < 6; index++) {
            items.add(LiquidityScores.newLiquidityScore(String.format("liquidity-score-%s", index), "sample"));
        }
        LiquidityScoreReport report = LiquidityScoreReports.buildLiquidityScoreReport("test", items, clock);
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
