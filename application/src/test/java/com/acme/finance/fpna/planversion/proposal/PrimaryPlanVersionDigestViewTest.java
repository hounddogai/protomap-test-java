package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryPlanVersionDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("code-742", "label-48");
        PrimaryPlanVersionDigestView view = PrimaryPlanVersionDigestViews.toPrimaryPlanVersionDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryPlanVersionDigestViews.toPrimaryPlanVersionDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
