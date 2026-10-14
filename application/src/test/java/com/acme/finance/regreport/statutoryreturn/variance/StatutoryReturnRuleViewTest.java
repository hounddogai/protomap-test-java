package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnRule item = StatutoryReturnRules.newStatutoryReturnRule("code-546", "name-299");
        StatutoryReturnRuleView view = StatutoryReturnRuleViews.toStatutoryReturnRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnRuleViews.toStatutoryReturnRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
