package com.acme.finance.fpna.variance.variancegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVarianceGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryVarianceGroupRequiredCodeRule rule = new PrimaryVarianceGroupRequiredCodeRule("primary variance group needs this field");
        PrimaryVarianceGroup item = PrimaryVarianceGroups.newPrimaryVarianceGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
