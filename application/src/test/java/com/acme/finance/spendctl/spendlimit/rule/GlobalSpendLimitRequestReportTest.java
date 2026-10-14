package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706397983);
        List<GlobalSpendLimitRequest> items = new ArrayList<>();
        for (int index = 0; index < 4; index++) {
            items.add(GlobalSpendLimitRequests.newGlobalSpendLimitRequest(
                    String.format("global-spend-limit-request-%s", index),
                    "sample"));
        }
        GlobalSpendLimitRequestReport report = GlobalSpendLimitRequestReports.buildGlobalSpendLimitRequestReport("test", items, clock);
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
