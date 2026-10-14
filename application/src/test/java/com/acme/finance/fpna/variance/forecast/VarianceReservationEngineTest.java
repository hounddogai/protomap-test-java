package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceReservationEngine engine = VarianceReservationEngines.defaultVarianceReservationEngine(Flags.newRegistry());
        VarianceReservation item = VarianceReservations.newVarianceReservation("code-836", "name-642");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
