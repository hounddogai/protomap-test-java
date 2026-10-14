package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualBankStatementGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("code-811", "name-165");
        ManualBankStatementGroupView view = ManualBankStatementGroupViews.toManualBankStatementGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualBankStatementGroupViews.toManualBankStatementGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
