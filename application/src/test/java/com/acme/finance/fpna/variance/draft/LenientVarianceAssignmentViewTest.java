package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("code-94", "label-681");
        LenientVarianceAssignmentView view = LenientVarianceAssignmentViews.toLenientVarianceAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientVarianceAssignmentViews.toLenientVarianceAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
