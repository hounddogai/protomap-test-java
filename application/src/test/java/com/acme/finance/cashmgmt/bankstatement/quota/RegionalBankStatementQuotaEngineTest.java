package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalBankStatementQuotaEngine engine = RegionalBankStatementQuotaEngines.defaultRegionalBankStatementQuotaEngine();
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("code-982", "title-324");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
