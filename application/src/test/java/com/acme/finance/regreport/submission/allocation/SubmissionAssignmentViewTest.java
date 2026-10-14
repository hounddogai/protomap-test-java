package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("code-852", "name-114");
        SubmissionAssignmentView view = SubmissionAssignmentViews.toSubmissionAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionAssignmentViews.toSubmissionAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
