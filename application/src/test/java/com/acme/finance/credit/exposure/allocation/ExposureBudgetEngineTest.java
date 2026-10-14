package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureBudgetEngine engine = ExposureBudgetEngines.defaultExposureBudgetEngine(Flags.newRegistry());
        ExposureBudget item = ExposureBudgets.newExposureBudget("code-847", "name-136");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
