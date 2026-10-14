package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionQuota item = DistributionQuotas.newDistributionQuota("code-985", "label-791");
        DistributionQuotaView view = DistributionQuotaViews.toDistributionQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionQuotaViews.toDistributionQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
