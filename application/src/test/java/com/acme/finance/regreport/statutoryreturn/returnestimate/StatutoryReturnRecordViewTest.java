package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("code-175", "name-562");
        StatutoryReturnRecordView view = StatutoryReturnRecordViews.toStatutoryReturnRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnRecordViews.toStatutoryReturnRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
