package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedSweepTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("code-230", "title-747");
        CappedSweepTemplateView view = CappedSweepTemplateViews.toCappedSweepTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedSweepTemplateViews.toCappedSweepTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
