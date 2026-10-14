package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanRecord item = HeadcountPlanRecords.newHeadcountPlanRecord("code-792", "label-126");
        HeadcountPlanRecordView view = HeadcountPlanRecordViews.toHeadcountPlanRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanRecordViews.toHeadcountPlanRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
