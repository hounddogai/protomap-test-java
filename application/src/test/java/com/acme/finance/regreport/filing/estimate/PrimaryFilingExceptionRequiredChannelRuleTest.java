package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        PrimaryFilingExceptionRequiredChannelRule rule = new PrimaryFilingExceptionRequiredChannelRule("primary filing exception needs this field");
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
