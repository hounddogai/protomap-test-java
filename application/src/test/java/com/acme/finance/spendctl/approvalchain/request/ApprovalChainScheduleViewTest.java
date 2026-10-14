package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ApprovalChainScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("code-193", "title-103");
        ApprovalChainScheduleView view = ApprovalChainScheduleViews.toApprovalChainScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ApprovalChainScheduleViews.toApprovalChainScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
