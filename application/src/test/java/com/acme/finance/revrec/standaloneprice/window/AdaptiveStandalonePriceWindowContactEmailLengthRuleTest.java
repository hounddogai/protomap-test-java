package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        AdaptiveStandalonePriceWindowContactEmailLengthRule rule = new AdaptiveStandalonePriceWindowContactEmailLengthRule(1000);
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("x", "y");
        item.setContactEmail("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
