package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionDigestRequiredCodeRule rule = new ProvisionDigestRequiredCodeRule("provision digest needs this field");
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
