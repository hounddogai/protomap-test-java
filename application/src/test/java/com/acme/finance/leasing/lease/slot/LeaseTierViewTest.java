package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseTier item = LeaseTiers.newLeaseTier("code-285", "label-467");
        LeaseTierView view = LeaseTierViews.toLeaseTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseTierViews.toLeaseTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
