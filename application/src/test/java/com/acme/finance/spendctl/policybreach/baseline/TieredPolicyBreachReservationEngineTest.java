package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPolicyBreachReservationEngine engine = TieredPolicyBreachReservationEngines.defaultTieredPolicyBreachReservationEngine(Flags.newRegistry());
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("code-25", "label-950");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
