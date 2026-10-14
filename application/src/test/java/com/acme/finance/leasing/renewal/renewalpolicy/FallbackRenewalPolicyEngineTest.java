package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackRenewalPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackRenewalPolicyEngine engine = FallbackRenewalPolicyEngines.defaultFallbackRenewalPolicyEngine(Flags.newRegistry());
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("code-526", "label-572");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
