package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingVarianceCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("code-799", "title-323");
        PendingVarianceCycleView view = PendingVarianceCycleViews.toPendingVarianceCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingVarianceCycleViews.toPendingVarianceCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
