package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantRequest item = CovenantRequests.newCovenantRequest("code-227", "label-198");
        CovenantRequestView view = CovenantRequestViews.toCovenantRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantRequestViews.toCovenantRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
