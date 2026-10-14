package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PrimaryReceiptManifestRequiredChecksumRule rule = new PrimaryReceiptManifestRequiredChecksumRule("primary receipt manifest needs a value");
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
