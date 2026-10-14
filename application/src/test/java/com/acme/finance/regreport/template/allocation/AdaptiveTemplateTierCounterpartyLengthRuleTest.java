package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateTierCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        AdaptiveTemplateTierCounterpartyLengthRule rule = new AdaptiveTemplateTierCounterpartyLengthRule(86400);
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("x", "y");
        item.setCounterparty("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
