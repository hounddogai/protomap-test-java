package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionRequest item = CashPositionRequests.newCashPositionRequest("code-703", "title-55");
        CashPositionRequestView view = CashPositionRequestViews.toCashPositionRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionRequestViews.toCashPositionRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
