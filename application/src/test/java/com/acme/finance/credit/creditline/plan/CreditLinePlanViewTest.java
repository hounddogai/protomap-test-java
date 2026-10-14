package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLinePlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLinePlan item = CreditLinePlans.newCreditLinePlan("code-752", "title-308");
        CreditLinePlanView view = CreditLinePlanViews.toCreditLinePlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLinePlanViews.toCreditLinePlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
