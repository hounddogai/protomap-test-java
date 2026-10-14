package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnDigestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        StatutoryReturnDigestRequiredExternalRefRule rule = new StatutoryReturnDigestRequiredExternalRefRule("statutory return digest needs a value");
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
