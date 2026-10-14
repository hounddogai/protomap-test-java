package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalReconciliationExceptionApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        RegionalReconciliationExceptionApprovalLimitRangeRule rule = new RegionalReconciliationExceptionApprovalLimitRangeRule(8.6, 4337.5);
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("x", "y");
        item.setApprovalLimit(4339.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
