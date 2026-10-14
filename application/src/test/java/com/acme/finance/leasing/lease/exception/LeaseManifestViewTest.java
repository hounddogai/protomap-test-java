package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseManifest item = LeaseManifests.newLeaseManifest("code-262", "name-92");
        LeaseManifestView view = LeaseManifestViews.toLeaseManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseManifestViews.toLeaseManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
