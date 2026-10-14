package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualSummaryEngine engine = AccrualSummaryEngines.defaultAccrualSummaryEngine(Flags.newRegistry());
        AccrualSummary item = AccrualSummaries.newAccrualSummary("code-403", "name-824");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
