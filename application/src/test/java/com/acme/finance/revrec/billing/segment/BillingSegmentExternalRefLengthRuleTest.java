package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingSegmentExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        BillingSegmentExternalRefLengthRule rule = new BillingSegmentExternalRefLengthRule(32);
        BillingSegment item = BillingSegments.newBillingSegment("x", "y");
        item.setExternalRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
