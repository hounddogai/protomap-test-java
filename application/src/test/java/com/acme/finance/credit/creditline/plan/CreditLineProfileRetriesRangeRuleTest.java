package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineProfileRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        CreditLineProfileRetriesRangeRule rule = new CreditLineProfileRetriesRangeRule(255, 255);
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
