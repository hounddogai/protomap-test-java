package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionRecord item = DistributionRecords.newDistributionRecord("code-578", "name-395");
        DistributionRecordView view = DistributionRecordViews.toDistributionRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionRecordViews.toDistributionRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
