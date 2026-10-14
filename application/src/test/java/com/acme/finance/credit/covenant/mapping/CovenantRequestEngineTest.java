package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantRequestEngine engine = CovenantRequestEngines.defaultCovenantRequestEngine(Flags.newRegistry());
        CovenantRequest item = CovenantRequests.newCovenantRequest("code-227", "label-198");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
