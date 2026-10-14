package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultSpendLimitReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultSpendLimitReview item = DefaultSpendLimitReviews.newDefaultSpendLimitReview("code-611", "name-605");
        DefaultSpendLimitReviewView view = DefaultSpendLimitReviewViews.toDefaultSpendLimitReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultSpendLimitReviewViews.toDefaultSpendLimitReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
