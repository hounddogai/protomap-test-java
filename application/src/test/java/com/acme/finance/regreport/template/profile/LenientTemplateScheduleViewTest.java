package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientTemplateScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("code-907", "title-125");
        LenientTemplateScheduleView view = LenientTemplateScheduleViews.toLenientTemplateScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientTemplateScheduleViews.toLenientTemplateScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
