package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("code-546", "title-576");
        CommitmentSummaryView view = CommitmentSummaryViews.toCommitmentSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentSummaryViews.toCommitmentSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
