package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseQuota item = LeaseQuotas.newLeaseQuota("code-572", "label-160");
        LeaseQuotaView view = LeaseQuotaViews.toLeaseQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseQuotaViews.toLeaseQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
