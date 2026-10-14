package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("code-641", "label-790");
        CreditLineProfileView view = CreditLineProfileViews.toCreditLineProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineProfileViews.toCreditLineProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
