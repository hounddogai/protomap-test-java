package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxReturnPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredTaxReturnPolicyCodeLengthRule rule = new TieredTaxReturnPolicyCodeLengthRule(16);
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
