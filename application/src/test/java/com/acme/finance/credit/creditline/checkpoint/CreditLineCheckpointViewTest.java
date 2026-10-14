package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("code-233", "title-753");
        CreditLineCheckpointView view = CreditLineCheckpointViews.toCreditLineCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineCheckpointViews.toCreditLineCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
