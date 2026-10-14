package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("code-410", "label-334");
        PrimaryTemplateNoticeView view = PrimaryTemplateNoticeViews.toPrimaryTemplateNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryTemplateNoticeViews.toPrimaryTemplateNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
