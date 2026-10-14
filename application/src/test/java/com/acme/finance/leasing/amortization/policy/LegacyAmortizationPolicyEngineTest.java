package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAmortizationPolicyEngine engine = LegacyAmortizationPolicyEngines.defaultLegacyAmortizationPolicyEngine(Flags.newRegistry());
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("code-236", "label-244");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
