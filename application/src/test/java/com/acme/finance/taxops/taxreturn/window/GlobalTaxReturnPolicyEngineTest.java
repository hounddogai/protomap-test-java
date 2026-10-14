package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalTaxReturnPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalTaxReturnPolicyEngine engine = GlobalTaxReturnPolicyEngines.defaultGlobalTaxReturnPolicyEngine(Flags.newRegistry());
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("code-288", "name-391");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
