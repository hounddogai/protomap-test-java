package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredPoolAgreementRequiredNameRule rule = new TieredPoolAgreementRequiredNameRule("tiered pool agreement needs an entry");
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
