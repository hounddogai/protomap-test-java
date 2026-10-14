package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("code-363", "label-627");
        BatchedHeadcountPlanManifestView view = BatchedHeadcountPlanManifestViews.toBatchedHeadcountPlanManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedHeadcountPlanManifestViews.toBatchedHeadcountPlanManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
