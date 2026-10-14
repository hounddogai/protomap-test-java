package com.acme.finance.fpna.variance.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceProfileRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        VarianceProfileRequiredOwnerIdRule rule = new VarianceProfileRequiredOwnerIdRule("variance profile needs a value");
        VarianceProfile item = VarianceProfiles.newVarianceProfile("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
