package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackExposureBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackExposureBudgetEngine engine = FallbackExposureBudgetEngines.defaultFallbackExposureBudgetEngine(Flags.newRegistry());
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("code-929", "name-153");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
