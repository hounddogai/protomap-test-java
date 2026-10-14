package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalBatch item = RenewalBatches.newRenewalBatch("code-68", "name-759");
        RenewalBatchView view = RenewalBatchViews.toRenewalBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalBatchViews.toRenewalBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
