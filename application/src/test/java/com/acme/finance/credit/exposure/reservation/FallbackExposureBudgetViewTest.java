package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackExposureBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("code-929", "name-153");
        FallbackExposureBudgetView view = FallbackExposureBudgetViews.toFallbackExposureBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackExposureBudgetViews.toFallbackExposureBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
