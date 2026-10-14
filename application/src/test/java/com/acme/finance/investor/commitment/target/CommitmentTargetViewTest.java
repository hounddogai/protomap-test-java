package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("code-718", "title-416");
        CommitmentTargetView view = CommitmentTargetViews.toCommitmentTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentTargetViews.toCommitmentTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
