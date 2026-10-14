package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundAgreementEngine engine = FundAgreementEngines.defaultFundAgreementEngine();
        FundAgreement item = FundAgreements.newFundAgreement("code-150", "title-189");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
