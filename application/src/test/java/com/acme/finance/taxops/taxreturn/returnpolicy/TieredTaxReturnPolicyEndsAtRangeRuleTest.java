package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxReturnPolicyEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        TieredTaxReturnPolicyEndsAtRangeRule rule = new TieredTaxReturnPolicyEndsAtRangeRule(32, 80);
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
