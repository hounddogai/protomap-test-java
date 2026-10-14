package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("code-665", "title-798");
        StandalonePriceRuleView view = StandalonePriceRuleViews.toStandalonePriceRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceRuleViews.toStandalonePriceRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
