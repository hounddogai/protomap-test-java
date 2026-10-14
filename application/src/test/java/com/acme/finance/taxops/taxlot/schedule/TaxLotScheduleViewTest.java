package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotScheduleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotSchedule item = TaxLotSchedules.newTaxLotSchedule("code-903", "label-44");
        TaxLotScheduleView view = TaxLotScheduleViews.toTaxLotScheduleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotScheduleViews.toTaxLotScheduleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
