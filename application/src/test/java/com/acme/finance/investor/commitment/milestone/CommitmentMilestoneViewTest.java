package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentMilestone item = CommitmentMilestones.newCommitmentMilestone("code-337", "name-149");
        CommitmentMilestoneView view = CommitmentMilestoneViews.toCommitmentMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentMilestoneViews.toCommitmentMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
