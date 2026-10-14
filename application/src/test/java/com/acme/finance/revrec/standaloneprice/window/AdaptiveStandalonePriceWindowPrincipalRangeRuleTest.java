package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        AdaptiveStandalonePriceWindowPrincipalRangeRule rule = new AdaptiveStandalonePriceWindowPrincipalRangeRule(0.1, 1383.3);
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("x", "y");
        item.setPrincipal(1384.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
