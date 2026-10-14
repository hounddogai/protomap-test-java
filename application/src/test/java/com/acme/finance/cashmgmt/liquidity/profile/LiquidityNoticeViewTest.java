package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("code-228", "label-153");
        LiquidityNoticeView view = LiquidityNoticeViews.toLiquidityNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityNoticeViews.toLiquidityNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
