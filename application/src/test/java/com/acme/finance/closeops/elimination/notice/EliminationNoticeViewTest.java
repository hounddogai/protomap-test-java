package com.acme.finance.closeops.elimination.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationNotice item = EliminationNotices.newEliminationNotice("code-594", "label-134");
        EliminationNoticeView view = EliminationNoticeViews.toEliminationNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationNoticeViews.toEliminationNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
