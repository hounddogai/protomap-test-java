package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("code-723", "name-250");
        LegacySpendLimitWindowView view = LegacySpendLimitWindowViews.toLegacySpendLimitWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacySpendLimitWindowViews.toLegacySpendLimitWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
