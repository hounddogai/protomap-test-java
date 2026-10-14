package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("code-154", "label-749");
        PendingSubmissionBudgetView view = PendingSubmissionBudgetViews.toPendingSubmissionBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingSubmissionBudgetViews.toPendingSubmissionBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
