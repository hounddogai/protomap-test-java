package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("code-551", "title-667");
        PlanVersionDigestView view = PlanVersionDigestViews.toPlanVersionDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionDigestViews.toPlanVersionDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
