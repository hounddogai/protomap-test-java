package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveBankStatementQuotaEngine engine = AdaptiveBankStatementQuotaEngines.defaultAdaptiveBankStatementQuotaEngine();
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("code-854", "name-878");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
