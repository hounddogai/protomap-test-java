package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("code-948", "label-70");
        ScheduledTemplateAuditView view = ScheduledTemplateAuditViews.toScheduledTemplateAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledTemplateAuditViews.toScheduledTemplateAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
