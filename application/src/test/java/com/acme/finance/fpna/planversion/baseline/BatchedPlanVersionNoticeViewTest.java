package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("code-83", "name-725");
        BatchedPlanVersionNoticeView view = BatchedPlanVersionNoticeViews.toBatchedPlanVersionNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPlanVersionNoticeViews.toBatchedPlanVersionNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
