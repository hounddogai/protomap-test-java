package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualStandalonePriceRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("code-423", "title-194");
        ManualStandalonePriceRuleView view = ManualStandalonePriceRuleViews.toManualStandalonePriceRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualStandalonePriceRuleViews.toManualStandalonePriceRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
