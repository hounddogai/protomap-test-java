package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundSummary item = FundSummaries.newFundSummary("code-332", "name-84");
        FundSummaryView view = FundSummaryViews.toFundSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundSummaryViews.toFundSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
