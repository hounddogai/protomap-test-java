package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseDigestRequiredCodeRule rule = new PeriodCloseDigestRequiredCodeRule("period close digest needs this field");
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
