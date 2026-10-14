package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("code-399", "name-289");
        BatchedCovenantNoticeView view = BatchedCovenantNoticeViews.toBatchedCovenantNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedCovenantNoticeViews.toBatchedCovenantNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
