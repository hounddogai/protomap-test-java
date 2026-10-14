package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedSubmissionAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedSubmissionAssignment item = WeightedSubmissionAssignments.newWeightedSubmissionAssignment("code-941", "name-104");
        WeightedSubmissionAssignmentView view = WeightedSubmissionAssignmentViews.toWeightedSubmissionAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedSubmissionAssignmentViews.toWeightedSubmissionAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
