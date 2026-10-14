package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("code-518", "name-406");
        PeriodCloseMappingView view = PeriodCloseMappingViews.toPeriodCloseMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseMappingViews.toPeriodCloseMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
