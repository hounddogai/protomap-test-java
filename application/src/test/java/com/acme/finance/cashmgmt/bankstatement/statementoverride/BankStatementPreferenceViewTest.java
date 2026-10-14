package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("code-659", "label-826");
        BankStatementPreferenceView view = BankStatementPreferenceViews.toBankStatementPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementPreferenceViews.toBankStatementPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
