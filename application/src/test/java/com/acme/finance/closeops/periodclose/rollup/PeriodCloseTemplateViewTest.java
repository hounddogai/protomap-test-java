package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("code-885", "name-543");
        PeriodCloseTemplateView view = PeriodCloseTemplateViews.toPeriodCloseTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseTemplateViews.toPeriodCloseTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
