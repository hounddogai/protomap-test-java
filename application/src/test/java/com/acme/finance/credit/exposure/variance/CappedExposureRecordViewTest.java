package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedExposureRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("code-523", "name-500");
        CappedExposureRecordView view = CappedExposureRecordViews.toCappedExposureRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedExposureRecordViews.toCappedExposureRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
