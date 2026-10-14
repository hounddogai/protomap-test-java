package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxReturnNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("code-105", "name-384");
        TaxReturnNoticeView view = TaxReturnNoticeViews.toTaxReturnNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxReturnNoticeViews.toTaxReturnNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
