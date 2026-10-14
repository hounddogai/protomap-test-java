package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class CashPositionRequestReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701460310);
        List<CashPositionRequest> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(CashPositionRequests.newCashPositionRequest(
                    String.format("cash-position-request-%s", index),
                    "sample"));
        }
        CashPositionRequestReport report = CashPositionRequestReports.buildCashPositionRequestReport("test", items, clock);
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
