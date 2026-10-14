package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateSegment item = TemplateSegments.newTemplateSegment("code-607", "name-693");
        TemplateSegmentView view = TemplateSegmentViews.toTemplateSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateSegmentViews.toTemplateSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
