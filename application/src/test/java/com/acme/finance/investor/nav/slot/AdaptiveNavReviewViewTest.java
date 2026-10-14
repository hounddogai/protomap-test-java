package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveNavReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("code-780", "label-361");
        AdaptiveNavReviewView view = AdaptiveNavReviewViews.toAdaptiveNavReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveNavReviewViews.toAdaptiveNavReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
