package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("code-7", "name-505");
        CreditLineMilestoneView view = CreditLineMilestoneViews.toCreditLineMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineMilestoneViews.toCreditLineMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
