package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ProvisionDigestRequiredNameRule rule = new ProvisionDigestRequiredNameRule("provision digest needs a value");
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
