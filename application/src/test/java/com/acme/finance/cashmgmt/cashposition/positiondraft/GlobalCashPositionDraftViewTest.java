package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("code-157", "label-127");
        GlobalCashPositionDraftView view = GlobalCashPositionDraftViews.toGlobalCashPositionDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCashPositionDraftViews.toGlobalCashPositionDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
