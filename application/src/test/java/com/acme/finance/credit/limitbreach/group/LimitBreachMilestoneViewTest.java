package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("code-394", "label-87");
        LimitBreachMilestoneView view = LimitBreachMilestoneViews.toLimitBreachMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachMilestoneViews.toLimitBreachMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
