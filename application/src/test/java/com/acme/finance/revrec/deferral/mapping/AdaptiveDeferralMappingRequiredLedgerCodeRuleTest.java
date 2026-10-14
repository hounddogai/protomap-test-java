package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralMappingRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AdaptiveDeferralMappingRequiredLedgerCodeRule rule = new AdaptiveDeferralMappingRequiredLedgerCodeRule("adaptive deferral mapping needs an entry");
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
