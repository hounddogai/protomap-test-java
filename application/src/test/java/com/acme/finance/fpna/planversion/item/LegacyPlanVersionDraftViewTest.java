package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("code-355", "label-850");
        LegacyPlanVersionDraftView view = LegacyPlanVersionDraftViews.toLegacyPlanVersionDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyPlanVersionDraftViews.toLegacyPlanVersionDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
