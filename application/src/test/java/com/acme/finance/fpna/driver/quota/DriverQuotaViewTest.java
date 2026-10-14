package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverQuota item = DriverQuotas.newDriverQuota("code-934", "title-524");
        DriverQuotaView view = DriverQuotaViews.toDriverQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverQuotaViews.toDriverQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
