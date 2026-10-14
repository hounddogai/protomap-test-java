package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusReview item = NexusReviews.newNexusReview("code-181", "name-346");
        NexusReviewView view = NexusReviewViews.toNexusReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusReviewViews.toNexusReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
