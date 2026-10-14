package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("code-194", "title-941");
        AdaptiveHeadcountPlanCheckpointView view = AdaptiveHeadcountPlanCheckpointViews.toAdaptiveHeadcountPlanCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveHeadcountPlanCheckpointViews.toAdaptiveHeadcountPlanCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
