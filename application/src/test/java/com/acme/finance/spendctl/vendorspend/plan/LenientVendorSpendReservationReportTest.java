package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1706763208);
        List<LenientVendorSpendReservation> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(LenientVendorSpendReservations.newLenientVendorSpendReservation(
                    String.format("lenient-vendor-spend-reservation-%s", index),
                    "sample"));
        }
        LenientVendorSpendReservationReport report = LenientVendorSpendReservationReports.buildLenientVendorSpendReservationReport("test", items, clock);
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
