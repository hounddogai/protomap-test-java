package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedStatutoryReturnClaimRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        BatchedStatutoryReturnClaimRequiredCurrencyRule rule = new BatchedStatutoryReturnClaimRequiredCurrencyRule("batched statutory return claim needs this field");
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
