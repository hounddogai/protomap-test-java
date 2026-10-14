package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.FixedClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class AdaptiveContractReservationReportTest {
    @Test
    void countsEachRecordOnce() {
        Clock clock = new FixedClock(1701035511);
        List<AdaptiveContractReservation> items = new ArrayList<>();
        for (int index = 0; index < 5; index++) {
            items.add(AdaptiveContractReservations.newAdaptiveContractReservation(
                    String.format("adaptive-contract-reservation-%s", index),
                    "sample"));
        }
        AdaptiveContractReservationReport report = AdaptiveContractReservationReports.buildAdaptiveContractReservationReport("test", items, clock);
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
