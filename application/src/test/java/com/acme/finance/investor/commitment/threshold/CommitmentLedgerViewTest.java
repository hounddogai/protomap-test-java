package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("code-595", "title-459");
        CommitmentLedgerView view = CommitmentLedgerViews.toCommitmentLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentLedgerViews.toCommitmentLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
