package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedTemplateReservationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedTemplateReservation item = BatchedTemplateReservations.newBatchedTemplateReservation("code-30", "name-124");
        BatchedTemplateReservationView view = BatchedTemplateReservationViews.toBatchedTemplateReservationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedTemplateReservationViews.toBatchedTemplateReservationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
