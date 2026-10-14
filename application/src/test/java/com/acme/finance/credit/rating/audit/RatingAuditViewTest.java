package com.acme.finance.credit.rating.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingAudit item = RatingAudits.newRatingAudit("code-14", "title-938");
        RatingAuditView view = RatingAuditViews.toRatingAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingAuditViews.toRatingAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
