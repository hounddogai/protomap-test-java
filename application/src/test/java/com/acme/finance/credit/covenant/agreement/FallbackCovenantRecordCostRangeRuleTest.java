package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        FallbackCovenantRecordCostRangeRule rule = new FallbackCovenantRecordCostRangeRule(8.2, 2026.0);
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("x", "y");
        item.setCost(2027.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
