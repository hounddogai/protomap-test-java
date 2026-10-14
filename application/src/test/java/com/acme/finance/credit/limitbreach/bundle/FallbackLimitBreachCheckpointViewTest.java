package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackLimitBreachCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackLimitBreachCheckpoint item = FallbackLimitBreachCheckpoints.newFallbackLimitBreachCheckpoint("code-774", "name-52");
        FallbackLimitBreachCheckpointView view = FallbackLimitBreachCheckpointViews.toFallbackLimitBreachCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackLimitBreachCheckpointViews.toFallbackLimitBreachCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
