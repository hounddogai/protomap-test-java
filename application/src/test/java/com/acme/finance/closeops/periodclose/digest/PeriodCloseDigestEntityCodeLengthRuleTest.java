package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseDigestEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PeriodCloseDigestEntityCodeLengthRule rule = new PeriodCloseDigestEntityCodeLengthRule(3600);
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
