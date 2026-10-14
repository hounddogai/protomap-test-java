package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractVarianceWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ContractVarianceWindowDaysRangeRule rule = new ContractVarianceWindowDaysRangeRule(16, 86400);
        ContractVariance item = ContractVariances.newContractVariance("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
