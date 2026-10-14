package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingEliminationDigestRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        RollingEliminationDigestRequiredChannelRule rule = new RollingEliminationDigestRequiredChannelRule("rolling elimination digest needs an entry");
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
