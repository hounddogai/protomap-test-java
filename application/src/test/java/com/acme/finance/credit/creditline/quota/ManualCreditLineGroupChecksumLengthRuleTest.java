package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCreditLineGroupChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ManualCreditLineGroupChecksumLengthRule rule = new ManualCreditLineGroupChecksumLengthRule(86400);
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
