package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateReview item = TemplateReviews.newTemplateReview("code-71", "name-34");
        TemplateReviewView view = TemplateReviewViews.toTemplateReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateReviewViews.toTemplateReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
