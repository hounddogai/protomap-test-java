package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingRatingRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("code-525", "name-358");
        PendingRatingRequestView view = PendingRatingRequestViews.toPendingRatingRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingRatingRequestViews.toPendingRatingRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
