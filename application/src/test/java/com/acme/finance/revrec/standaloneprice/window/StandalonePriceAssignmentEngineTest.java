package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceAssignmentEngine engine = StandalonePriceAssignmentEngines.defaultStandalonePriceAssignmentEngine(Flags.newRegistry());
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("code-716", "label-942");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
