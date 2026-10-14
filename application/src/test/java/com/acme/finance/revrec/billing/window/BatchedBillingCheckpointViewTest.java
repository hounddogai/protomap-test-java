package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("code-216", "name-125");
        BatchedBillingCheckpointView view = BatchedBillingCheckpointViews.toBatchedBillingCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedBillingCheckpointViews.toBatchedBillingCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
