package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("code-553", "label-917");
        PrimaryRightOfUseQuotaView view = PrimaryRightOfUseQuotaViews.toPrimaryRightOfUseQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryRightOfUseQuotaViews.toPrimaryRightOfUseQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
