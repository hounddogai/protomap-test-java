package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalValidationDigestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        SeasonalValidationDigestQuantityRangeRule rule = new SeasonalValidationDigestQuantityRangeRule(64, 3600);
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
