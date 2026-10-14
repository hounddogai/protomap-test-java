package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingRollupPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        WithholdingRollupPrincipalRangeRule rule = new WithholdingRollupPrincipalRangeRule(3.5, 162.0);
        WithholdingRollup item = WithholdingRollups.newWithholdingRollup("x", "y");
        item.setPrincipal(163.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
