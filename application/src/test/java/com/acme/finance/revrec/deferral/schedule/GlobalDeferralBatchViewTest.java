package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalDeferralBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("code-148", "label-427");
        GlobalDeferralBatchView view = GlobalDeferralBatchViews.toGlobalDeferralBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalDeferralBatchViews.toGlobalDeferralBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
