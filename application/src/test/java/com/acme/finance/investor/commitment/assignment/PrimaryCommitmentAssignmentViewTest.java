package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("code-267", "label-422");
        PrimaryCommitmentAssignmentView view = PrimaryCommitmentAssignmentViews.toPrimaryCommitmentAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryCommitmentAssignmentViews.toPrimaryCommitmentAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
