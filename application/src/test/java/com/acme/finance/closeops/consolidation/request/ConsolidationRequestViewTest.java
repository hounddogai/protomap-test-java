package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationRequest item = ConsolidationRequests.newConsolidationRequest("code-567", "label-278");
        ConsolidationRequestView view = ConsolidationRequestViews.toConsolidationRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationRequestViews.toConsolidationRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
