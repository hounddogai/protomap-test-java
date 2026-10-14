package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFundWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("code-92", "name-608");
        RollingFundWindowView view = RollingFundWindowViews.toRollingFundWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFundWindowViews.toRollingFundWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
