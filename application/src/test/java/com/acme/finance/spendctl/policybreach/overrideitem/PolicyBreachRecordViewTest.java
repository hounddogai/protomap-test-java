package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("code-996", "label-301");
        PolicyBreachRecordView view = PolicyBreachRecordViews.toPolicyBreachRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachRecordViews.toPolicyBreachRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
