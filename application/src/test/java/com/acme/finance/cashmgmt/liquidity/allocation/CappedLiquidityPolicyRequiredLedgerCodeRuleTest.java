package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        CappedLiquidityPolicyRequiredLedgerCodeRule rule = new CappedLiquidityPolicyRequiredLedgerCodeRule("capped liquidity policy needs a value");
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
