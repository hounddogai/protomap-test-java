package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalValidationSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("code-114", "name-501");
        RegionalValidationSegmentView view = RegionalValidationSegmentViews.toRegionalValidationSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalValidationSegmentViews.toRegionalValidationSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
