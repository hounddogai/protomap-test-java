package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultBankStatementDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("code-683", "name-266");
        DefaultBankStatementDraftView view = DefaultBankStatementDraftViews.toDefaultBankStatementDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultBankStatementDraftViews.toDefaultBankStatementDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
