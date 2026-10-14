package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionReservationEngine engine = ProvisionReservationEngines.defaultProvisionReservationEngine(Flags.newRegistry());
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("code-858", "label-289");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
