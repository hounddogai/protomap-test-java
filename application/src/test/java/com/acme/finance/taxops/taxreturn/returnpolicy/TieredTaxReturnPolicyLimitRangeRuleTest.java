package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxReturnPolicyLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        TieredTaxReturnPolicyLimitRangeRule rule = new TieredTaxReturnPolicyLimitRangeRule(86400, 86400);
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
