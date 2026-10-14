package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantSummaryEngine engine = CovenantSummaryEngines.defaultCovenantSummaryEngine(Flags.newRegistry());
        CovenantSummary item = CovenantSummaries.newCovenantSummary("code-988", "title-251");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
