package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("code-99", "label-701");
        LiquidityQuotaView view = LiquidityQuotaViews.toLiquidityQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityQuotaViews.toLiquidityQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
