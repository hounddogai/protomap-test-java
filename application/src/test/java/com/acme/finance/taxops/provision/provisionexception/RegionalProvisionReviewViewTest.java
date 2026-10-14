package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalProvisionReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("code-333", "label-328");
        RegionalProvisionReviewView view = RegionalProvisionReviewViews.toRegionalProvisionReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalProvisionReviewViews.toRegionalProvisionReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
