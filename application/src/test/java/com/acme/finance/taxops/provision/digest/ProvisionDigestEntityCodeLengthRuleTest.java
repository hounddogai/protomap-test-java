package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionDigestEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ProvisionDigestEntityCodeLengthRule rule = new ProvisionDigestEntityCodeLengthRule(255);
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("x", "y");
        item.setEntityCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
