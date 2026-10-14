package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingDigest item = RatingDigests.newRatingDigest("code-190", "title-89");
        RatingDigestView view = RatingDigestViews.toRatingDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingDigestViews.toRatingDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
