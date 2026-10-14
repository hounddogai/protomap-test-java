package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationRecord item = EliminationRecords.newEliminationRecord("code-433", "title-490");
        EliminationRecordView view = EliminationRecordViews.toEliminationRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationRecordViews.toEliminationRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
