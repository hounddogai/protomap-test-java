package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingException item = RatingExceptions.newRatingException("code-366", "name-262");
        RatingExceptionView view = RatingExceptionViews.toRatingExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingExceptionViews.toRatingExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
