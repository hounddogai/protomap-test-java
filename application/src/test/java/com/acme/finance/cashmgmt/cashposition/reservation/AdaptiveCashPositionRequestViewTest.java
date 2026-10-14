package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("code-699", "label-170");
        AdaptiveCashPositionRequestView view = AdaptiveCashPositionRequestViews.toAdaptiveCashPositionRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCashPositionRequestViews.toAdaptiveCashPositionRequestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
