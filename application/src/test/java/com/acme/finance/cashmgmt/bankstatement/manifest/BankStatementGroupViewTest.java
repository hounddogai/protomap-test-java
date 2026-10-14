package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("code-607", "label-991");
        BankStatementGroupView view = BankStatementGroupViews.toBankStatementGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementGroupViews.toBankStatementGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
