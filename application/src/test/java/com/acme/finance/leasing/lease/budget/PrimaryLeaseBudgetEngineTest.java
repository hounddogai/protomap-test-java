package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryLeaseBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryLeaseBudgetEngine engine = PrimaryLeaseBudgetEngines.defaultPrimaryLeaseBudgetEngine(Flags.newRegistry());
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("code-308", "title-48");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
