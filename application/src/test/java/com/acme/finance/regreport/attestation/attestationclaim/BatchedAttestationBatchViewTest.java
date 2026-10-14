package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedAttestationBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedAttestationBatch item = BatchedAttestationBatches.newBatchedAttestationBatch("code-668", "name-830");
        BatchedAttestationBatchView view = BatchedAttestationBatchViews.toBatchedAttestationBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedAttestationBatchViews.toBatchedAttestationBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
