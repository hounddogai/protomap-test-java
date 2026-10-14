package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingSpendLimitReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingSpendLimitReview item = RollingSpendLimitReviews.newRollingSpendLimitReview("code-654", "label-514");
        RollingSpendLimitReviewView view = RollingSpendLimitReviewViews.toRollingSpendLimitReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingSpendLimitReviewViews.toRollingSpendLimitReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
