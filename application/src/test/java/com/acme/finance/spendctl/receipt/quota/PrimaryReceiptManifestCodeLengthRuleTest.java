package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryReceiptManifestCodeLengthRule rule = new PrimaryReceiptManifestCodeLengthRule(32);
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
