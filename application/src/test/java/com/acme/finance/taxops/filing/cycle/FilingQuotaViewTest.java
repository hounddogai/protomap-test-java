package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingQuotaViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-837", "title-728");
        FilingQuotaView view = FilingQuotaViews.toFilingQuotaView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingQuotaViews.toFilingQuotaViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
