package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseCycle item = LeaseCycles.newLeaseCycle("code-495", "name-606");
        LeaseCycleView view = LeaseCycleViews.toLeaseCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseCycleViews.toLeaseCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
