package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantLedgerApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        CovenantLedgerApprovalLimitRangeRule rule = new CovenantLedgerApprovalLimitRangeRule(6.5, 194.3);
        CovenantLedger item = CovenantLedgers.newCovenantLedger("x", "y");
        item.setApprovalLimit(195.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
