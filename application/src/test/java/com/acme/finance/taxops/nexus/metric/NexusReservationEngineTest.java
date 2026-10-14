package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusReservationEngine engine = NexusReservationEngines.defaultNexusReservationEngine(Flags.newRegistry());
        NexusReservation item = NexusReservations.newNexusReservation("code-92", "label-480");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
