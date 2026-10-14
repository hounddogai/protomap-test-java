package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("code-752", "label-380");
        LegacyBankStatementPolicyView view = LegacyBankStatementPolicyViews.toLegacyBankStatementPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyBankStatementPolicyViews.toLegacyBankStatementPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
