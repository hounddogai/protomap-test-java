package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAgreementCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        AccrualAgreementCostRangeRule rule = new AccrualAgreementCostRangeRule(3.1, 4647.2);
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("x", "y");
        item.setCost(4648.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
