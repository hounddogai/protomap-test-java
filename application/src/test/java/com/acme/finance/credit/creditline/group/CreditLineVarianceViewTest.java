package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("code-3", "name-633");
        CreditLineVarianceView view = CreditLineVarianceViews.toCreditLineVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineVarianceViews.toCreditLineVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
