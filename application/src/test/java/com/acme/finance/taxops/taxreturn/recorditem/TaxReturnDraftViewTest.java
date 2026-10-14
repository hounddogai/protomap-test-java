package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("code-456", "title-79");
        TaxReturnDraftView view = TaxReturnDraftViews.toTaxReturnDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnDraftViews.toTaxReturnDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
