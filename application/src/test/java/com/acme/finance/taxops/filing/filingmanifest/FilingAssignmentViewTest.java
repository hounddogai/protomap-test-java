package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-400", "title-249");
        FilingAssignmentView view = FilingAssignmentViews.toFilingAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingAssignmentViews.toFilingAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
