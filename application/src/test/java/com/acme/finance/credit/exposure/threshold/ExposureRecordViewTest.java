package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureRecord item = ExposureRecords.newExposureRecord("code-8", "label-177");
        ExposureRecordView view = ExposureRecordViews.toExposureRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureRecordViews.toExposureRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
