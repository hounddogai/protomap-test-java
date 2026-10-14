package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingBankStatementClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("code-47", "label-500");
        PendingBankStatementClaimView view = PendingBankStatementClaimViews.toPendingBankStatementClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingBankStatementClaimViews.toPendingBankStatementClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
