package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("code-2", "name-567");
        PrimaryLimitBreachSegmentView view = PrimaryLimitBreachSegmentViews.toPrimaryLimitBreachSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryLimitBreachSegmentViews.toPrimaryLimitBreachSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
