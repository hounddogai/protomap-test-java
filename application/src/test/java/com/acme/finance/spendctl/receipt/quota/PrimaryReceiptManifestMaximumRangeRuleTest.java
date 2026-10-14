package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PrimaryReceiptManifestMaximumRangeRule rule = new PrimaryReceiptManifestMaximumRangeRule(9.1, 3035.6);
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("x", "y");
        item.setMaximum(3037.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
