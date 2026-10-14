package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("code-471", "title-261");
        RightOfUseReviewView view = RightOfUseReviewViews.toRightOfUseReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseReviewViews.toRightOfUseReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
