package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureSegment item = ExposureSegments.newExposureSegment("code-44", "label-267");
        ExposureSegmentView view = ExposureSegmentViews.toExposureSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureSegmentViews.toExposureSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
