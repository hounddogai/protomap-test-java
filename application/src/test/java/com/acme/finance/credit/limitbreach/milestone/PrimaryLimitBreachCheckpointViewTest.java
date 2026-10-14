package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("code-755", "label-705");
        PrimaryLimitBreachCheckpointView view = PrimaryLimitBreachCheckpointViews.toPrimaryLimitBreachCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryLimitBreachCheckpointViews.toPrimaryLimitBreachCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
