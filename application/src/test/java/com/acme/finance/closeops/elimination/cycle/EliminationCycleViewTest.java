package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationCycle item = EliminationCycles.newEliminationCycle("code-316", "label-366");
        EliminationCycleView view = EliminationCycleViews.toEliminationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationCycleViews.toEliminationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
