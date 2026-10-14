package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentRecord item = CommitmentRecords.newCommitmentRecord("code-433", "name-559");
        CommitmentRecordView view = CommitmentRecordViews.toCommitmentRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentRecordViews.toCommitmentRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
