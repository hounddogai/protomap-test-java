package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RatingAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RatingAgreement item = RatingAgreements.newRatingAgreement("code-768", "name-877");
        RatingAgreementView view = RatingAgreementViews.toRatingAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RatingAgreementViews.toRatingAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
