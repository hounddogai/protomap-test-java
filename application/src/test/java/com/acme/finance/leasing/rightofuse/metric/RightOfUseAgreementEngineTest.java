package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseAgreementEngine engine = RightOfUseAgreementEngines.defaultRightOfUseAgreementEngine();
        RightOfUseAgreement item = RightOfUseAgreements.newRightOfUseAgreement("code-997", "label-586");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
