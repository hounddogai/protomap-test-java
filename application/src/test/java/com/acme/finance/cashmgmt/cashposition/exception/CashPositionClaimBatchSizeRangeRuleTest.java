package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionClaimBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CashPositionClaimBatchSizeRangeRule rule = new CashPositionClaimBatchSizeRangeRule(120, 86400);
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
