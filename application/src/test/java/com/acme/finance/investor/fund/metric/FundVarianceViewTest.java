package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundVariance item = FundVariances.newFundVariance("code-312", "name-964");
        FundVarianceView view = FundVarianceViews.toFundVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundVarianceViews.toFundVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
