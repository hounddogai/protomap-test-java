package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationRollup item = EliminationRollups.newEliminationRollup("code-29", "name-264");
        EliminationRollupView view = EliminationRollupViews.toEliminationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationRollupViews.toEliminationRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
