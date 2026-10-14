package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationNotice item = AllocationNotices.newAllocationNotice("code-810", "label-920");
        AllocationNoticeView view = AllocationNoticeViews.toAllocationNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationNoticeViews.toAllocationNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
