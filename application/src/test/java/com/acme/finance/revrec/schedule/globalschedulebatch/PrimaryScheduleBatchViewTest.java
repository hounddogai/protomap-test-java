package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("code-936", "title-282");
        PrimaryScheduleBatchView view = PrimaryScheduleBatchViews.toPrimaryScheduleBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryScheduleBatchViews.toPrimaryScheduleBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
