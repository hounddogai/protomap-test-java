package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("code-966", "title-973");
        SpendLimitRecordView view = SpendLimitRecordViews.toSpendLimitRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitRecordViews.toSpendLimitRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
