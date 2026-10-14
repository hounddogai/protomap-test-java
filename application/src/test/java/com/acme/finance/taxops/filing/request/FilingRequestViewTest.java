package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingRequest item = FilingRequests.newFilingRequest("code-428", "title-675");
        FilingRequestView view = FilingRequestViews.toFilingRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingRequestViews.toFilingRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
