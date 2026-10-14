package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("code-974", "name-975");
        CovenantAdjustmentView view = CovenantAdjustmentViews.toCovenantAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantAdjustmentViews.toCovenantAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
