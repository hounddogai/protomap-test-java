package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("code-891", "title-224");
        HeadcountPlanPolicyView view = HeadcountPlanPolicyViews.toHeadcountPlanPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanPolicyViews.toHeadcountPlanPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
