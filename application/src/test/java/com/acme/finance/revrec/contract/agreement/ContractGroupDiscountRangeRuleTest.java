package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractGroupDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ContractGroupDiscountRangeRule rule = new ContractGroupDiscountRangeRule(3.6, 1357.8);
        ContractGroup item = ContractGroups.newContractGroup("x", "y");
        item.setDiscount(1359.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
