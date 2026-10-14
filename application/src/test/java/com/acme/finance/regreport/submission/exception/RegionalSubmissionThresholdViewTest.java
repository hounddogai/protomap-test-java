package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalSubmissionThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("code-585", "title-384");
        RegionalSubmissionThresholdView view = RegionalSubmissionThresholdViews.toRegionalSubmissionThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalSubmissionThresholdViews.toRegionalSubmissionThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
