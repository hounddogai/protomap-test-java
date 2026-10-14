package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingNotice item = FilingNotices.newFilingNotice("code-558", "name-563");
        FilingNoticeView view = FilingNoticeViews.toFilingNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingNoticeViews.toFilingNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
