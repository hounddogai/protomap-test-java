package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("code-198", "label-574");
        AmortizationMilestoneView view = AmortizationMilestoneViews.toAmortizationMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationMilestoneViews.toAmortizationMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
