package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualStandalonePriceRuleRequiredTitleRule rule = new ManualStandalonePriceRuleRequiredTitleRule("manual standalone price rule needs an entry");
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
