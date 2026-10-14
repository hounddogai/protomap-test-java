package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanClaim item = HeadcountPlanClaims.newHeadcountPlanClaim("code-330", "label-215");
        HeadcountPlanClaimView view = HeadcountPlanClaimViews.toHeadcountPlanClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanClaimViews.toHeadcountPlanClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
