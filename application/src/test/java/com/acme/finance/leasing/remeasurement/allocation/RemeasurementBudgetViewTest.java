package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("code-269", "name-938");
        RemeasurementBudgetView view = RemeasurementBudgetViews.toRemeasurementBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementBudgetViews.toRemeasurementBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
