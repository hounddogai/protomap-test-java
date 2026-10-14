package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WithholdingDigestTitleLengthRule rule = new WithholdingDigestTitleLengthRule(1000);
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
