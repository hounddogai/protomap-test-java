package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPolicyBreachRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("code-475", "name-741");
        ManualPolicyBreachRecordView view = ManualPolicyBreachRecordViews.toManualPolicyBreachRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPolicyBreachRecordViews.toManualPolicyBreachRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
