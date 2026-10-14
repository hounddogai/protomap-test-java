package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("code-763", "label-223");
        LiquidityRequestView view = LiquidityRequestViews.toLiquidityRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityRequestViews.toLiquidityRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
