package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationMilestone item = EliminationMilestones.newEliminationMilestone("code-743", "name-601");
        EliminationMilestoneView view = EliminationMilestoneViews.toEliminationMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationMilestoneViews.toEliminationMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
