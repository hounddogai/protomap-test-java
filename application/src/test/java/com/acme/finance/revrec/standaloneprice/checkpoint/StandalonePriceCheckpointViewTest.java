package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("code-388", "name-582");
        StandalonePriceCheckpointView view = StandalonePriceCheckpointViews.toStandalonePriceCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceCheckpointViews.toStandalonePriceCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
