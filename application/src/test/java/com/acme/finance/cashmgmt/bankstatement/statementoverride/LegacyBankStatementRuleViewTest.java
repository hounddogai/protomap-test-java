package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("code-379", "label-436");
        LegacyBankStatementRuleView view = LegacyBankStatementRuleViews.toLegacyBankStatementRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyBankStatementRuleViews.toLegacyBankStatementRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
