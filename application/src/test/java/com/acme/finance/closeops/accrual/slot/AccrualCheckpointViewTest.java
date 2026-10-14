package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("code-790", "name-158");
        AccrualCheckpointView view = AccrualCheckpointViews.toAccrualCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualCheckpointViews.toAccrualCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
