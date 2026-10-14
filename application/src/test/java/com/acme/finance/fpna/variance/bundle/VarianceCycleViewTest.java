package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceCycle item = VarianceCycles.newVarianceCycle("code-825", "title-182");
        VarianceCycleView view = VarianceCycleViews.toVarianceCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceCycleViews.toVarianceCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
