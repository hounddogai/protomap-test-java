package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TaxLotNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("code-776", "name-635");
        TaxLotNoticeView view = TaxLotNoticeViews.toTaxLotNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TaxLotNoticeViews.toTaxLotNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
