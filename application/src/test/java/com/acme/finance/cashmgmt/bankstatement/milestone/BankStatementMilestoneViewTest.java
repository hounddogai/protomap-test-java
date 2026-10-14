package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementMilestone item = BankStatementMilestones.newBankStatementMilestone("code-931", "title-890");
        BankStatementMilestoneView view = BankStatementMilestoneViews.toBankStatementMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementMilestoneViews.toBankStatementMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
