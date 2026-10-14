package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingRollupContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        WithholdingRollupContactEmailLengthRule rule = new WithholdingRollupContactEmailLengthRule(86400);
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
