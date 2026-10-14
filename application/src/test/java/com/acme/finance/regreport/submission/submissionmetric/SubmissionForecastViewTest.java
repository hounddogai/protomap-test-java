package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("code-983", "label-160");
        SubmissionForecastView view = SubmissionForecastViews.toSubmissionForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionForecastViews.toSubmissionForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
