package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseRecord item = LeaseRecords.newLeaseRecord("code-46", "label-795");
        LeaseRecordView view = LeaseRecordViews.toLeaseRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseRecordViews.toLeaseRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
