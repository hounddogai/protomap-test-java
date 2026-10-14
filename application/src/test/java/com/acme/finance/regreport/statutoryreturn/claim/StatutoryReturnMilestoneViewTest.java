package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("code-242", "name-587");
        StatutoryReturnMilestoneView view = StatutoryReturnMilestoneViews.toStatutoryReturnMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnMilestoneViews.toStatutoryReturnMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
