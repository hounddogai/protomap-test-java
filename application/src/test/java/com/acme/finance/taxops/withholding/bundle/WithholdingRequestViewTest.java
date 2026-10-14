package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("code-354", "name-361");
        WithholdingRequestView view = WithholdingRequestViews.toWithholdingRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingRequestViews.toWithholdingRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
