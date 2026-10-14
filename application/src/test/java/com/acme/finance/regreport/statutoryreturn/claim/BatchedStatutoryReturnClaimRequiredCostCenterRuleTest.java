package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedStatutoryReturnClaimRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        BatchedStatutoryReturnClaimRequiredCostCenterRule rule = new BatchedStatutoryReturnClaimRequiredCostCenterRule("batched statutory return claim needs an entry");
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
