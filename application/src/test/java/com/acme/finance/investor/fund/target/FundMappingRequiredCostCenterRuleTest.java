package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundMappingRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        FundMappingRequiredCostCenterRule rule = new FundMappingRequiredCostCenterRule("fund mapping needs this field");
        FundMapping item = FundMappings.newFundMapping("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
