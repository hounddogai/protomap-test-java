package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("code-838", "label-106");
        LiquidityDigestView view = LiquidityDigestViews.toLiquidityDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityDigestViews.toLiquidityDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
