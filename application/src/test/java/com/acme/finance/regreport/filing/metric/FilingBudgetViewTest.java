package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingBudget item = FilingBudgets.newFilingBudget("code-192", "title-477");
        FilingBudgetView view = FilingBudgetViews.toFilingBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingBudgetViews.toFilingBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
