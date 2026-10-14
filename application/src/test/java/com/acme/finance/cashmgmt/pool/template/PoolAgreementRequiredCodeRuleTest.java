package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolAgreementRequiredCodeRule rule = new PoolAgreementRequiredCodeRule("pool agreement needs an entry");
        PoolAgreement item = PoolAgreements.newPoolAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
