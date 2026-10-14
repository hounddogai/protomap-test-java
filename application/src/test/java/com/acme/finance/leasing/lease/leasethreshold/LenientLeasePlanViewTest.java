package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientLeasePlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientLeasePlan item = LenientLeasePlans.newLenientLeasePlan("code-461", "name-261");
        LenientLeasePlanView view = LenientLeasePlanViews.toLenientLeasePlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientLeasePlanViews.toLenientLeasePlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
