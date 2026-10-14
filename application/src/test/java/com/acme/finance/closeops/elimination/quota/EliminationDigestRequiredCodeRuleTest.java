package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationDigestRequiredCodeRule rule = new EliminationDigestRequiredCodeRule("elimination digest needs this field");
        EliminationDigest item = EliminationDigests.newEliminationDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
