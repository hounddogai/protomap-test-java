package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultRenewalAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultRenewalAssignment item = DefaultRenewalAssignments.newDefaultRenewalAssignment("code-654", "title-564");
        DefaultRenewalAssignmentView view = DefaultRenewalAssignmentViews.toDefaultRenewalAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultRenewalAssignmentViews.toDefaultRenewalAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
