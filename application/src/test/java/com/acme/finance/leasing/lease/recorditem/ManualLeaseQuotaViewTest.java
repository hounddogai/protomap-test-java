package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLeaseQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("code-190", "title-452");
        ManualLeaseQuotaView view = ManualLeaseQuotaViews.toManualLeaseQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLeaseQuotaViews.toManualLeaseQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
