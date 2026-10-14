package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateTierRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        AdaptiveTemplateTierRequiredCounterpartyRule rule = new AdaptiveTemplateTierRequiredCounterpartyRule("adaptive template tier needs an entry");
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
