package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentScore item = CommitmentScores.newCommitmentScore("code-605", "label-966");
        CommitmentScoreView view = CommitmentScoreViews.toCommitmentScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentScoreViews.toCommitmentScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
