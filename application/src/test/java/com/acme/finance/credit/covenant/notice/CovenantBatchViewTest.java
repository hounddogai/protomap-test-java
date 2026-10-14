package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantBatch item = CovenantBatches.newCovenantBatch("code-483", "label-983");
        CovenantBatchView view = CovenantBatchViews.toCovenantBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantBatchViews.toCovenantBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
