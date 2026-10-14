package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredPlanVersionRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredPlanVersionRule item = TieredPlanVersionRules.newTieredPlanVersionRule("code-503", "name-157");
        TieredPlanVersionRuleView view = TieredPlanVersionRuleViews.toTieredPlanVersionRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredPlanVersionRuleViews.toTieredPlanVersionRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
