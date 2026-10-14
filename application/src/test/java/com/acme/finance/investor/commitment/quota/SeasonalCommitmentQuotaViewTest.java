package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCommitmentQuota item = SeasonalCommitmentQuotas.newSeasonalCommitmentQuota("code-892", "label-594");
        SeasonalCommitmentQuotaView view = SeasonalCommitmentQuotaViews.toSeasonalCommitmentQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCommitmentQuotaViews.toSeasonalCommitmentQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
