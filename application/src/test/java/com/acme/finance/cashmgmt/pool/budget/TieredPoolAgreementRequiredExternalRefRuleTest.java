package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        TieredPoolAgreementRequiredExternalRefRule rule = new TieredPoolAgreementRequiredExternalRefRule("tiered pool agreement needs an entry");
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
