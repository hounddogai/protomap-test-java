package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateRecord item = TemplateRecords.newTemplateRecord("code-108", "name-781");
        TemplateRecordView view = TemplateRecordViews.toTemplateRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateRecordViews.toTemplateRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
