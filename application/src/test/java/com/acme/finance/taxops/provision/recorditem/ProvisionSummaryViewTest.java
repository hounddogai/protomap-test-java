package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("code-548", "title-944");
        ProvisionSummaryView view = ProvisionSummaryViews.toProvisionSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionSummaryViews.toProvisionSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
