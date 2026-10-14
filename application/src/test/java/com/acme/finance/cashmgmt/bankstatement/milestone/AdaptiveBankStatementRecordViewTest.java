package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("code-824", "name-846");
        AdaptiveBankStatementRecordView view = AdaptiveBankStatementRecordViews.toAdaptiveBankStatementRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveBankStatementRecordViews.toAdaptiveBankStatementRecordViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
