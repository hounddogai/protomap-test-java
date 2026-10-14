package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("code-236", "title-568");
        SubmissionTemplateView view = SubmissionTemplateViews.toSubmissionTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionTemplateViews.toSubmissionTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
