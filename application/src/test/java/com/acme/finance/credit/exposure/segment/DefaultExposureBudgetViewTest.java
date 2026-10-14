package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultExposureBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("code-587", "name-696");
        DefaultExposureBudgetView view = DefaultExposureBudgetViews.toDefaultExposureBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultExposureBudgetViews.toDefaultExposureBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
