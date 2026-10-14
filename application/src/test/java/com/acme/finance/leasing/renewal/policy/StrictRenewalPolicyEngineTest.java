package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictRenewalPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictRenewalPolicyEngine engine = StrictRenewalPolicyEngines.defaultStrictRenewalPolicyEngine(Flags.newRegistry());
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("code-168", "title-214");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
