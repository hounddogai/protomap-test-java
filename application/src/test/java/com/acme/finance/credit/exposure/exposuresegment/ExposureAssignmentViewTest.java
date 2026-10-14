package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("code-724", "label-807");
        ExposureAssignmentView view = ExposureAssignmentViews.toExposureAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureAssignmentViews.toExposureAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
