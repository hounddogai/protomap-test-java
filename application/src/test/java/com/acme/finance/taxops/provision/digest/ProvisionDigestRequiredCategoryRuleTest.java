package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionDigestRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ProvisionDigestRequiredCategoryRule rule = new ProvisionDigestRequiredCategoryRule("provision digest needs an entry");
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
