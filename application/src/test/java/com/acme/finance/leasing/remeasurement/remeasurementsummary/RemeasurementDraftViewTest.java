package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("code-782", "name-554");
        RemeasurementDraftView view = RemeasurementDraftViews.toRemeasurementDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementDraftViews.toRemeasurementDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
