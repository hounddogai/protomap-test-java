package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("code-767", "name-232");
        BankStatementWindowView view = BankStatementWindowViews.toBankStatementWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementWindowViews.toBankStatementWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
