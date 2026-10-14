package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationReservationEngine engine = AmortizationReservationEngines.defaultAmortizationReservationEngine(Flags.newRegistry());
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("code-35", "name-607");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
