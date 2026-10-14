package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("code-686", "name-513");
        TieredSubmissionBudgetView view = TieredSubmissionBudgetViews.toTieredSubmissionBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredSubmissionBudgetViews.toTieredSubmissionBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
