package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("code-972", "title-969");
        SeasonalAccrualAssignmentView view = SeasonalAccrualAssignmentViews.toSeasonalAccrualAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalAccrualAssignmentViews.toSeasonalAccrualAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
