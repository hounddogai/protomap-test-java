package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseAssignment item = RightOfUseAssignments.newRightOfUseAssignment("code-409", "name-393");
        RightOfUseAssignmentView view = RightOfUseAssignmentViews.toRightOfUseAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseAssignmentViews.toRightOfUseAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
