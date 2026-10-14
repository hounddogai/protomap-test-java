package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationDigestCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ValidationDigestCostCenterLengthRule rule = new ValidationDigestCostCenterLengthRule(120);
        ValidationDigest item = ValidationDigests.newValidationDigest("x", "y");
        item.setCostCenter("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
