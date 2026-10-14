package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionDraft item = CashPositionDrafts.newCashPositionDraft("code-430", "title-998");
        CashPositionDraftView view = CashPositionDraftViews.toCashPositionDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionDraftViews.toCashPositionDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
