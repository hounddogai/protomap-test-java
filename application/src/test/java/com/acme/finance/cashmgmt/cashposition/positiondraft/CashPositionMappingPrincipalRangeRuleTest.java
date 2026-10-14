package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionMappingPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CashPositionMappingPrincipalRangeRule rule = new CashPositionMappingPrincipalRangeRule(6.4, 4585.1);
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("x", "y");
        item.setPrincipal(4586.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
