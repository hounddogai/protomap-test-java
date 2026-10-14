package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("code-444", "title-353");
        BankStatementQuotaView view = BankStatementQuotaViews.toBankStatementQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementQuotaViews.toBankStatementQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
