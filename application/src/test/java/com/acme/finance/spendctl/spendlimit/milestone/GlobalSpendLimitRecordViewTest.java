package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("code-906", "label-586");
        GlobalSpendLimitRecordView view = GlobalSpendLimitRecordViews.toGlobalSpendLimitRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalSpendLimitRecordViews.toGlobalSpendLimitRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
