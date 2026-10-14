package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("code-303", "name-976");
        StatutoryReturnNoticeView view = StatutoryReturnNoticeViews.toStatutoryReturnNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnNoticeViews.toStatutoryReturnNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
