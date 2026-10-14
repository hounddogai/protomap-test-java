package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingRecord item = FilingRecords.newFilingRecord("code-637", "title-186");
        FilingRecordView view = FilingRecordViews.toFilingRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingRecordViews.toFilingRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
