package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTaxReturnRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("code-203", "label-984");
        DefaultTaxReturnRequestView view = DefaultTaxReturnRequestViews.toDefaultTaxReturnRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTaxReturnRequestViews.toDefaultTaxReturnRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
