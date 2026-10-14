package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("code-999", "title-286");
        FallbackPolicyBreachRecordView view = FallbackPolicyBreachRecordViews.toFallbackPolicyBreachRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPolicyBreachRecordViews.toFallbackPolicyBreachRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
