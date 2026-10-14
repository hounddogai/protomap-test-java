package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingGroup item = RatingGroups.newRatingGroup("code-29", "title-713");
        RatingGroupView view = RatingGroupViews.toRatingGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingGroupViews.toRatingGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
