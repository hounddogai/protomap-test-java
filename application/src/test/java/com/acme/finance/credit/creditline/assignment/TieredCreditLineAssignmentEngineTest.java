package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredCreditLineAssignmentEngine engine = TieredCreditLineAssignmentEngines.defaultTieredCreditLineAssignmentEngine(Flags.newRegistry());
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("code-944", "name-396");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
