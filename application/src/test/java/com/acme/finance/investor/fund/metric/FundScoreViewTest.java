package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundScore item = FundScores.newFundScore("code-431", "title-988");
        FundScoreView view = FundScoreViews.toFundScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundScoreViews.toFundScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
