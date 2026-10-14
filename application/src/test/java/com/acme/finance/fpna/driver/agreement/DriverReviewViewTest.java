package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverReview item = DriverReviews.newDriverReview("code-476", "name-419");
        DriverReviewView view = DriverReviewViews.toDriverReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverReviewViews.toDriverReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
