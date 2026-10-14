package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionReview item = CashPositionReviews.newCashPositionReview("code-722", "title-592");
        CashPositionReviewView view = CashPositionReviewViews.toCashPositionReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionReviewViews.toCashPositionReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
