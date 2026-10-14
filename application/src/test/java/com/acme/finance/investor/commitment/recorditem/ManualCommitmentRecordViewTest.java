package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualCommitmentRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("code-947", "label-410");
        ManualCommitmentRecordView view = ManualCommitmentRecordViews.toManualCommitmentRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualCommitmentRecordViews.toManualCommitmentRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
