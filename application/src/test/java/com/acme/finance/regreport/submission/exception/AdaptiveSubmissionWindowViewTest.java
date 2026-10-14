package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveSubmissionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("code-931", "name-177");
        AdaptiveSubmissionWindowView view = AdaptiveSubmissionWindowViews.toAdaptiveSubmissionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveSubmissionWindowViews.toAdaptiveSubmissionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
