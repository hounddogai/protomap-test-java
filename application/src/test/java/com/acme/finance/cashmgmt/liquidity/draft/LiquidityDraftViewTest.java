package com.acme.finance.cashmgmt.liquidity.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LiquidityDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LiquidityDraft item = LiquidityDrafts.newLiquidityDraft("code-249", "name-335");
        LiquidityDraftView view = LiquidityDraftViews.toLiquidityDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LiquidityDraftViews.toLiquidityDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
