package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolQuota item = PoolQuotas.newPoolQuota("code-690", "label-450");
        PoolQuotaView view = PoolQuotaViews.toPoolQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolQuotaViews.toPoolQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
