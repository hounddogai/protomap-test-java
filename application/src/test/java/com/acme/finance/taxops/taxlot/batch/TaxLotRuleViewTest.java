package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotRule item = TaxLotRules.newTaxLotRule("code-689", "name-34");
        TaxLotRuleView view = TaxLotRuleViews.toTaxLotRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotRuleViews.toTaxLotRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
