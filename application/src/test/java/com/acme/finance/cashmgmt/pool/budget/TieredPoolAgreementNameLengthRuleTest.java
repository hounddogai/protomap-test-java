package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredPoolAgreementNameLengthRule rule = new TieredPoolAgreementNameLengthRule(120);
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
