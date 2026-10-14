package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackCovenantRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("code-900", "title-191");
        FallbackCovenantRecordView view = FallbackCovenantRecordViews.toFallbackCovenantRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackCovenantRecordViews.toFallbackCovenantRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
