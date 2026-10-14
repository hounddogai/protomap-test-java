package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingTaxLotDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("code-716", "name-717");
        PendingTaxLotDraftView view = PendingTaxLotDraftViews.toPendingTaxLotDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingTaxLotDraftViews.toPendingTaxLotDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
