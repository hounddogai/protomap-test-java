package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingCreditLineBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingCreditLineBundleEngine engine = RollingCreditLineBundleEngines.defaultRollingCreditLineBundleEngine(Flags.newRegistry());
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("code-460", "label-120");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
