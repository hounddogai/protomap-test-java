package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("code-670", "name-839");
        TemplateAssignmentView view = TemplateAssignmentViews.toTemplateAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateAssignmentViews.toTemplateAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
