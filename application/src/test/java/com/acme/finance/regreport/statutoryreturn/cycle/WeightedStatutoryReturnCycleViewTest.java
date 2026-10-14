package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("code-975", "label-318");
        WeightedStatutoryReturnCycleView view = WeightedStatutoryReturnCycleViews.toWeightedStatutoryReturnCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedStatutoryReturnCycleViews.toWeightedStatutoryReturnCycleViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
