package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackProvisionRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("code-884", "label-86");
        FallbackProvisionRecordView view = FallbackProvisionRecordViews.toFallbackProvisionRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackProvisionRecordViews.toFallbackProvisionRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
