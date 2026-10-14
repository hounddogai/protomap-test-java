package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingTemplate item = RatingTemplates.newRatingTemplate("code-176", "title-213");
        RatingTemplateView view = RatingTemplateViews.toRatingTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingTemplateViews.toRatingTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
