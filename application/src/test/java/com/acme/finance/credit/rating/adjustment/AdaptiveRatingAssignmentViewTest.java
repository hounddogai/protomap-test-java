package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("code-750", "label-405");
        AdaptiveRatingAssignmentView view = AdaptiveRatingAssignmentViews.toAdaptiveRatingAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveRatingAssignmentViews.toAdaptiveRatingAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
