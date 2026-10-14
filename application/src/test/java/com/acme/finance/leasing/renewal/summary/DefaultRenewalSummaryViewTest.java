package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultRenewalSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultRenewalSummary item = DefaultRenewalSummaries.newDefaultRenewalSummary("code-267", "title-610");
        DefaultRenewalSummaryView view = DefaultRenewalSummaryViews.toDefaultRenewalSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultRenewalSummaryViews.toDefaultRenewalSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
