package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureNotice item = ExposureNotices.newExposureNotice("code-715", "title-227");
        ExposureNoticeView view = ExposureNoticeViews.toExposureNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureNoticeViews.toExposureNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
