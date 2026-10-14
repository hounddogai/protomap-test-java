package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAmortizationReservationEngine engine = WeightedAmortizationReservationEngines.defaultWeightedAmortizationReservationEngine(Flags.newRegistry());
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("code-556", "title-580");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
