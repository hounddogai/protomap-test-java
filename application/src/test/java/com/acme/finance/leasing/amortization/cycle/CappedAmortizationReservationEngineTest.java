package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedAmortizationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedAmortizationReservationEngine engine = CappedAmortizationReservationEngines.defaultCappedAmortizationReservationEngine(Flags.newRegistry());
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("code-21", "label-952");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
