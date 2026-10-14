package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledTaxLotCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("code-368", "title-198");
        ScheduledTaxLotCheckpointView view = ScheduledTaxLotCheckpointViews.toScheduledTaxLotCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledTaxLotCheckpointViews.toScheduledTaxLotCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
