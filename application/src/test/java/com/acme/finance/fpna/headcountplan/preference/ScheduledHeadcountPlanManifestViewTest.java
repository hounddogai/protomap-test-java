package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledHeadcountPlanManifest item = ScheduledHeadcountPlanManifests.newScheduledHeadcountPlanManifest("code-567", "label-954");
        ScheduledHeadcountPlanManifestView view = ScheduledHeadcountPlanManifestViews.toScheduledHeadcountPlanManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledHeadcountPlanManifestViews.toScheduledHeadcountPlanManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
