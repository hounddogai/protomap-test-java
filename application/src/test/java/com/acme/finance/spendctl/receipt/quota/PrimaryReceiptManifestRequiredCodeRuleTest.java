package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryReceiptManifestRequiredCodeRule rule = new PrimaryReceiptManifestRequiredCodeRule("primary receipt manifest needs a value");
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
