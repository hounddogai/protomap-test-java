package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultForecastReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("code-4", "title-632");
        DefaultForecastReviewView view = DefaultForecastReviewViews.toDefaultForecastReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultForecastReviewViews.toDefaultForecastReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
