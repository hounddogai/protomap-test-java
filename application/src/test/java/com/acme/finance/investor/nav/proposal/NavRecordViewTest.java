package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavRecord item = NavRecords.newNavRecord("code-309", "label-559");
        NavRecordView view = NavRecordViews.toNavRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavRecordViews.toNavRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
