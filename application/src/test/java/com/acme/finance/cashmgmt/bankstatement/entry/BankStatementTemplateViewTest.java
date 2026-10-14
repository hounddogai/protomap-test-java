package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("code-776", "name-561");
        BankStatementTemplateView view = BankStatementTemplateViews.toBankStatementTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementTemplateViews.toBankStatementTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
