package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientFundBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("code-982", "name-594");
        LenientFundBatchView view = LenientFundBatchViews.toLenientFundBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientFundBatchViews.toLenientFundBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
