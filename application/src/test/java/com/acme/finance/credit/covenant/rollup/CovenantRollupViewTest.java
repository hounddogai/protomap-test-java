package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantRollup item = CovenantRollups.newCovenantRollup("code-350", "name-658");
        CovenantRollupView view = CovenantRollupViews.toCovenantRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantRollupViews.toCovenantRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
