package com.acme.finance.fpna.planversion.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PlanVersionRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PlanVersionRecord item = PlanVersionRecords.newPlanVersionRecord("code-895", "title-336");
        PlanVersionRecordView view = PlanVersionRecordViews.toPlanVersionRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PlanVersionRecordViews.toPlanVersionRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
