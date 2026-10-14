package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("code-81", "name-508");
        CommitmentGroupView view = CommitmentGroupViews.toCommitmentGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentGroupViews.toCommitmentGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
