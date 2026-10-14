package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CappedStatutoryReturnVarianceRequiredExternalRefRule rule = new CappedStatutoryReturnVarianceRequiredExternalRefRule(
                "capped statutory return variance needs this field");
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
