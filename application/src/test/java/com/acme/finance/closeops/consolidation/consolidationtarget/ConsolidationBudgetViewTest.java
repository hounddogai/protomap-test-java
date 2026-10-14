package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("code-939", "name-415");
        ConsolidationBudgetView view = ConsolidationBudgetViews.toConsolidationBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationBudgetViews.toConsolidationBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
