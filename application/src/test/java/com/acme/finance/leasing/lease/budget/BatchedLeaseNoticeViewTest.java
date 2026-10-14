package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedLeaseNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("code-269", "label-618");
        BatchedLeaseNoticeView view = BatchedLeaseNoticeViews.toBatchedLeaseNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedLeaseNoticeViews.toBatchedLeaseNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
