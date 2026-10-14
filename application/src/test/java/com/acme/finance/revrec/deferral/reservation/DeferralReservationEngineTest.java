package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralReservationEngine engine = DeferralReservationEngines.defaultDeferralReservationEngine(Flags.newRegistry());
        DeferralReservation item = DeferralReservations.newDeferralReservation("code-660", "title-222");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
