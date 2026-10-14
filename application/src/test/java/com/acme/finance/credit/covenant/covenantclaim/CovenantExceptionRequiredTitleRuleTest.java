package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CovenantExceptionRequiredTitleRule rule = new CovenantExceptionRequiredTitleRule("covenant exception needs an entry");
        CovenantException item = CovenantExceptions.newCovenantException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
