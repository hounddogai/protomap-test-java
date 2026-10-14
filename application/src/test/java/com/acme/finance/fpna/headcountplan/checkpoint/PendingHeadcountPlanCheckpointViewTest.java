package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("code-67", "title-851");
        PendingHeadcountPlanCheckpointView view = PendingHeadcountPlanCheckpointViews.toPendingHeadcountPlanCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingHeadcountPlanCheckpointViews.toPendingHeadcountPlanCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
