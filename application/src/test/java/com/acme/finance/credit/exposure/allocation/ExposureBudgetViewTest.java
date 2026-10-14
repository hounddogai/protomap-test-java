package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureBudget item = ExposureBudgets.newExposureBudget("code-847", "name-136");
        ExposureBudgetView view = ExposureBudgetViews.toExposureBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureBudgetViews.toExposureBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
