package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("code-756", "title-954");
        FallbackHeadcountPlanDraftView view = FallbackHeadcountPlanDraftViews.toFallbackHeadcountPlanDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackHeadcountPlanDraftViews.toFallbackHeadcountPlanDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
