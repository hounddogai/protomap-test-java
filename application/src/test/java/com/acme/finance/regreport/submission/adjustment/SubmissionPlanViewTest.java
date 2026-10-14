package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("code-826", "label-689");
        SubmissionPlanView view = SubmissionPlanViews.toSubmissionPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionPlanViews.toSubmissionPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
