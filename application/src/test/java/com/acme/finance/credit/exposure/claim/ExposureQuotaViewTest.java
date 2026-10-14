package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureQuota item = ExposureQuotas.newExposureQuota("code-424", "label-237");
        ExposureQuotaView view = ExposureQuotaViews.toExposureQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureQuotaViews.toExposureQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
