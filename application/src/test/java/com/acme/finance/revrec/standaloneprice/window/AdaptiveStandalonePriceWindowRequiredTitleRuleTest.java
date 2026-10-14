package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveStandalonePriceWindowRequiredTitleRule rule = new AdaptiveStandalonePriceWindowRequiredTitleRule("adaptive standalone price window needs an entry");
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
