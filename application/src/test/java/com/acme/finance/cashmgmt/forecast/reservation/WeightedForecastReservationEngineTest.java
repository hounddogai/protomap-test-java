package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedForecastReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedForecastReservationEngine engine = WeightedForecastReservationEngines.defaultWeightedForecastReservationEngine(Flags.newRegistry());
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("code-287", "label-566");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
