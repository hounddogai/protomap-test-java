package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("code-250", "label-150");
        RegionalPurchaseCardMilestoneView view = RegionalPurchaseCardMilestoneViews.toRegionalPurchaseCardMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalPurchaseCardMilestoneViews.toRegionalPurchaseCardMilestoneViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
