package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("code-437", "label-207");
        CapitalCallCheckpointView view = CapitalCallCheckpointViews.toCapitalCallCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallCheckpointViews.toCapitalCallCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
