package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalDriverMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("code-552", "name-709");
        RegionalDriverMilestoneView view = RegionalDriverMilestoneViews.toRegionalDriverMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalDriverMilestoneViews.toRegionalDriverMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
