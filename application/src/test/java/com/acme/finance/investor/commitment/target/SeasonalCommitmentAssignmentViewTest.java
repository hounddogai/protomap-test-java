package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("code-164", "title-430");
        SeasonalCommitmentAssignmentView view = SeasonalCommitmentAssignmentViews.toSeasonalCommitmentAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCommitmentAssignmentViews.toSeasonalCommitmentAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
