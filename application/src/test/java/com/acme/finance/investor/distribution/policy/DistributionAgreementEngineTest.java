package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionAgreementEngine engine = DistributionAgreementEngines.defaultDistributionAgreementEngine(Flags.newRegistry());
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("code-145", "label-808");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
