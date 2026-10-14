package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingDigestCodeLengthRule rule = new WithholdingDigestCodeLengthRule(255);
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
