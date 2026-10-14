package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedFundReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedFundReservationEngine engine = WeightedFundReservationEngines.defaultWeightedFundReservationEngine(Flags.newRegistry());
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("code-176", "title-396");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
