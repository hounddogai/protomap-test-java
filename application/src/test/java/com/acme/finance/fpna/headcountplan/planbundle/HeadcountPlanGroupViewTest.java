package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("code-429", "label-547");
        HeadcountPlanGroupView view = HeadcountPlanGroupViews.toHeadcountPlanGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanGroupViews.toHeadcountPlanGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
