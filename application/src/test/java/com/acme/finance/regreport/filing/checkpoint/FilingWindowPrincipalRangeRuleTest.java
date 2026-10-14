package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingWindowPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        FilingWindowPrincipalRangeRule rule = new FilingWindowPrincipalRangeRule(7.5, 127.5);
        FilingWindow item = FilingWindows.newFilingWindow("x", "y");
        item.setPrincipal(129.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
