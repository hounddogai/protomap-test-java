package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("code-854", "name-878");
        AdaptiveBankStatementQuotaView view = AdaptiveBankStatementQuotaViews.toAdaptiveBankStatementQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveBankStatementQuotaViews.toAdaptiveBankStatementQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
