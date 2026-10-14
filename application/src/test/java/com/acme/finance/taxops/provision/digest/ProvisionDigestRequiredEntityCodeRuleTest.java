package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionDigestRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ProvisionDigestRequiredEntityCodeRule rule = new ProvisionDigestRequiredEntityCodeRule("provision digest needs an entry");
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
