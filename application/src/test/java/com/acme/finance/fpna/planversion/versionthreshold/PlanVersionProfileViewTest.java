package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionProfile item = PlanVersionProfiles.newPlanVersionProfile("code-767", "title-150");
        PlanVersionProfileView view = PlanVersionProfileViews.toPlanVersionProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionProfileViews.toPlanVersionProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
