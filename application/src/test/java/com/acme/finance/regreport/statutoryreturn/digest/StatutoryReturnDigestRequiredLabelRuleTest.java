package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StatutoryReturnDigestRequiredLabelRule rule = new StatutoryReturnDigestRequiredLabelRule("statutory return digest needs an entry");
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
