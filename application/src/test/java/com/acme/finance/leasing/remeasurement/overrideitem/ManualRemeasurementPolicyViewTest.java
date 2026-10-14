package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("code-215", "label-666");
        ManualRemeasurementPolicyView view = ManualRemeasurementPolicyViews.toManualRemeasurementPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualRemeasurementPolicyViews.toManualRemeasurementPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
