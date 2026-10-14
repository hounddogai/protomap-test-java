package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RenewalExceptionRequiredTitleRule rule = new RenewalExceptionRequiredTitleRule("renewal exception needs an entry");
        RenewalException item = RenewalExceptions.newRenewalException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
