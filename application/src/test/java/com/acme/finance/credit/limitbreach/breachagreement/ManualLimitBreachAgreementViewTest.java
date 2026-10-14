package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualLimitBreachAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("code-833", "label-582");
        ManualLimitBreachAgreementView view = ManualLimitBreachAgreementViews.toManualLimitBreachAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualLimitBreachAgreementViews.toManualLimitBreachAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
