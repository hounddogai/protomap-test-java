package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalBankStatementProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("code-469", "title-25");
        GlobalBankStatementProfileView view = GlobalBankStatementProfileViews.toGlobalBankStatementProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalBankStatementProfileViews.toGlobalBankStatementProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
