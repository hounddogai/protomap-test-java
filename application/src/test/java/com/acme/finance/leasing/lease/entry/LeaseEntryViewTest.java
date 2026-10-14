package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseEntry item = LeaseEntries.newLeaseEntry("code-231", "title-891");
        LeaseEntryView view = LeaseEntryViews.toLeaseEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseEntryViews.toLeaseEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
