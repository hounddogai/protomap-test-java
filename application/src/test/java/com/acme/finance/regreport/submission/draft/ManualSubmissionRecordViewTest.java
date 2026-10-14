package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualSubmissionRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("code-370", "name-996");
        ManualSubmissionRecordView view = ManualSubmissionRecordViews.toManualSubmissionRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualSubmissionRecordViews.toManualSubmissionRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
