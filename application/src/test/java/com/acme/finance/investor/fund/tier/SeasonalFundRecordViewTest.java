package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalFundRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("code-229", "title-945");
        SeasonalFundRecordView view = SeasonalFundRecordViews.toSeasonalFundRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalFundRecordViews.toSeasonalFundRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
