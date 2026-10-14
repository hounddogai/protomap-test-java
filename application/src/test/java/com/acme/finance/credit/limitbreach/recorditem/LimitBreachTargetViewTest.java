package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("code-933", "name-438");
        LimitBreachTargetView view = LimitBreachTargetViews.toLimitBreachTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachTargetViews.toLimitBreachTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
