package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedValidationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("code-139", "title-972");
        BatchedValidationCheckpointView view = BatchedValidationCheckpointViews.toBatchedValidationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedValidationCheckpointViews.toBatchedValidationCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
