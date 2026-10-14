package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalProvisionExceptionRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        RegionalProvisionExceptionRequiredReviewerRule rule = new RegionalProvisionExceptionRequiredReviewerRule("regional provision exception needs an entry");
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
