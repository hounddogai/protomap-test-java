package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("code-478", "name-76");
        SeasonalCovenantNoticeView view = SeasonalCovenantNoticeViews.toSeasonalCovenantNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCovenantNoticeViews.toSeasonalCovenantNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
