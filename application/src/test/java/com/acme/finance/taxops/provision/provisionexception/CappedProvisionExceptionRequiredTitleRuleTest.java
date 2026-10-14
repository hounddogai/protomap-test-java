package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedProvisionExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedProvisionExceptionRequiredTitleRule rule = new CappedProvisionExceptionRequiredTitleRule("capped provision exception needs an entry");
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
