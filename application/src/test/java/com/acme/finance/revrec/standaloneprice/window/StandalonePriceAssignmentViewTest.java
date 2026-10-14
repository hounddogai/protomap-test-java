package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("code-716", "label-942");
        StandalonePriceAssignmentView view = StandalonePriceAssignmentViews.toStandalonePriceAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceAssignmentViews.toStandalonePriceAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
