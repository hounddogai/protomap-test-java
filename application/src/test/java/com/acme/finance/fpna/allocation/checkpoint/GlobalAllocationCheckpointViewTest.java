package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalAllocationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("code-774", "name-264");
        GlobalAllocationCheckpointView view = GlobalAllocationCheckpointViews.toGlobalAllocationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalAllocationCheckpointViews.toGlobalAllocationCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
