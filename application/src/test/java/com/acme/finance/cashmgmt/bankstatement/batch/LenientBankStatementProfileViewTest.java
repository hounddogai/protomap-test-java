package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientBankStatementProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("code-990", "name-798");
        LenientBankStatementProfileView view = LenientBankStatementProfileViews.toLenientBankStatementProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientBankStatementProfileViews.toLenientBankStatementProfileViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
