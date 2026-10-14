package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineRollup item = CreditLineRollups.newCreditLineRollup("code-941", "name-341");
        CreditLineRollupView view = CreditLineRollupViews.toCreditLineRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineRollupViews.toCreditLineRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
