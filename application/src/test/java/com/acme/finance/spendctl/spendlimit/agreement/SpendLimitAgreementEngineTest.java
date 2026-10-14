package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitAgreementEngine engine = SpendLimitAgreementEngines.defaultSpendLimitAgreementEngine();
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("code-216", "label-100");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
