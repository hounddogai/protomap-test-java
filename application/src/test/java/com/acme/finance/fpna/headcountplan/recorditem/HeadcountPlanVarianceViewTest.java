package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("code-491", "label-28");
        HeadcountPlanVarianceView view = HeadcountPlanVarianceViews.toHeadcountPlanVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanVarianceViews.toHeadcountPlanVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
