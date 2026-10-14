package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("code-270", "label-339");
        CashPositionCheckpointView view = CashPositionCheckpointViews.toCashPositionCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionCheckpointViews.toCashPositionCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
