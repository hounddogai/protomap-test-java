package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingSweepNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("code-765", "name-39");
        PendingSweepNoticeView view = PendingSweepNoticeViews.toPendingSweepNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingSweepNoticeViews.toPendingSweepNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
