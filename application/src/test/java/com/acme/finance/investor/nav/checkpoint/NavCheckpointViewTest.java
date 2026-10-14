package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("code-220", "label-291");
        NavCheckpointView view = NavCheckpointViews.toNavCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavCheckpointViews.toNavCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
