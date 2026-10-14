package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionSnapshot item = SubmissionSnapshots.newSubmissionSnapshot("code-473", "name-521");
        SubmissionSnapshotView view = SubmissionSnapshotViews.toSubmissionSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionSnapshotViews.toSubmissionSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
