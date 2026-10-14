package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("code-629", "name-336");
        LimitBreachAgreementView view = LimitBreachAgreementViews.toLimitBreachAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachAgreementViews.toLimitBreachAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
