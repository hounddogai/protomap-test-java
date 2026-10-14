package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveTaxLotDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveTaxLotDraft item = AdaptiveTaxLotDrafts.newAdaptiveTaxLotDraft("code-767", "title-957");
        AdaptiveTaxLotDraftView view = AdaptiveTaxLotDraftViews.toAdaptiveTaxLotDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveTaxLotDraftViews.toAdaptiveTaxLotDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
