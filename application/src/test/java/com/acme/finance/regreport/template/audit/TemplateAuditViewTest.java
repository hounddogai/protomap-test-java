package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateAuditViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateAudit item = TemplateAudits.newTemplateAudit("code-57", "name-100");
        TemplateAuditView view = TemplateAuditViews.toTemplateAuditView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateAuditViews.toTemplateAuditViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
