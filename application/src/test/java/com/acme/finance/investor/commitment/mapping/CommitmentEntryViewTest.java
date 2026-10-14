package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentEntry item = CommitmentEntries.newCommitmentEntry("code-469", "label-992");
        CommitmentEntryView view = CommitmentEntryViews.toCommitmentEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentEntryViews.toCommitmentEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
