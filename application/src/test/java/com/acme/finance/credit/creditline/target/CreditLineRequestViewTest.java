package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("code-457", "title-668");
        CreditLineRequestView view = CreditLineRequestViews.toCreditLineRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineRequestViews.toCreditLineRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
