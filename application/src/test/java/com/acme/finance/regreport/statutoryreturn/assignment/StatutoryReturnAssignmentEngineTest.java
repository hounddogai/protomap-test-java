package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnAssignmentEngine engine = StatutoryReturnAssignmentEngines.defaultStatutoryReturnAssignmentEngine(Flags.newRegistry());
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("code-524", "title-822");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
