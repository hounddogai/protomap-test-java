package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("code-25", "title-315");
        BatchedPaymentScheduleManifestView view = BatchedPaymentScheduleManifestViews.toBatchedPaymentScheduleManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPaymentScheduleManifestViews.toBatchedPaymentScheduleManifestViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
