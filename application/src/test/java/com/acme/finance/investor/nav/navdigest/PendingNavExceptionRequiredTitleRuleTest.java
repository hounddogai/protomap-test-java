package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingNavExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingNavExceptionRequiredTitleRule rule = new PendingNavExceptionRequiredTitleRule("pending nav exception needs an entry");
        PendingNavException item = PendingNavExceptions.newPendingNavException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
