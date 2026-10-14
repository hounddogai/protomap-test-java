package com.acme.finance.cashmgmt.bankstatement.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedBankStatementDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedBankStatementDraft item = CappedBankStatementDrafts.newCappedBankStatementDraft("code-871", "label-74");
        CappedBankStatementDraftView view = CappedBankStatementDraftViews.toCappedBankStatementDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedBankStatementDraftViews.toCappedBankStatementDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
