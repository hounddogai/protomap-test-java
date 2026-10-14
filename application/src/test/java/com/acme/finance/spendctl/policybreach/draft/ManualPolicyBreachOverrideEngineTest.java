package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPolicyBreachOverrideEngine engine = ManualPolicyBreachOverrideEngines.defaultManualPolicyBreachOverrideEngine(Flags.newRegistry());
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("code-309", "label-123");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
