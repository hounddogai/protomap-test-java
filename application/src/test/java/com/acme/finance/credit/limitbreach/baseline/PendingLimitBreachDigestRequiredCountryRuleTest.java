package com.acme.finance.credit.limitbreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLimitBreachDigestRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        PendingLimitBreachDigestRequiredCountryRule rule = new PendingLimitBreachDigestRequiredCountryRule("pending limit breach digest needs an entry");
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
