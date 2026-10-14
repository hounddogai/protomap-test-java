package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptDigestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ReceiptDigestLimitRangeRule rule = new ReceiptDigestLimitRangeRule(120, 3600);
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
