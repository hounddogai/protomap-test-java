package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryBillingTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryBillingTierEngine engine = PrimaryBillingTierEngines.defaultPrimaryBillingTierEngine(Flags.newRegistry());
        PrimaryBillingTier item = PrimaryBillingTiers.newPrimaryBillingTier("code-854", "title-370");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
