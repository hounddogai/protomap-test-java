package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("code-805", "name-851");
        RemeasurementAssignmentView view = RemeasurementAssignmentViews.toRemeasurementAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementAssignmentViews.toRemeasurementAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
