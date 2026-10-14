package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("code-319", "title-645");
        ScheduleTemplateView view = ScheduleTemplateViews.toScheduleTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleTemplateViews.toScheduleTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
