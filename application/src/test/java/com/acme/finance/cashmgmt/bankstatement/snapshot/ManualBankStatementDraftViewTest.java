package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualBankStatementDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualBankStatementDraft item = ManualBankStatementDrafts.newManualBankStatementDraft("code-338", "title-419");
        ManualBankStatementDraftView view = ManualBankStatementDraftViews.toManualBankStatementDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualBankStatementDraftViews.toManualBankStatementDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
