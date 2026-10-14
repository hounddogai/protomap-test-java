package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateProfile item = TemplateProfiles.newTemplateProfile("code-799", "title-751");
        TemplateProfileView view = TemplateProfileViews.toTemplateProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateProfileViews.toTemplateProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
