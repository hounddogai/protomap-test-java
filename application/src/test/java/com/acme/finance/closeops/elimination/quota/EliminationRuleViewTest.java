package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationRule item = EliminationRules.newEliminationRule("code-552", "name-329");
        EliminationRuleView view = EliminationRuleViews.toEliminationRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationRuleViews.toEliminationRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
