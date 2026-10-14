package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("code-266", "label-1");
        ScheduleBatchView view = ScheduleBatchViews.toScheduleBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleBatchViews.toScheduleBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
