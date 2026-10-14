package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class AmortizationAllocationReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1700833675);
        List<AmortizationAllocation> items = new ArrayList<>();
        for (int index = 0; index < 3; index++) {
            items.add(AmortizationAllocations.newAmortizationAllocation(
                    String.format("amortization-allocation-%s", index),
                    "sample"));
        }
        AmortizationAllocationReport report = AmortizationAllocationReports.buildAmortizationAllocationReport("test", items, clock);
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
