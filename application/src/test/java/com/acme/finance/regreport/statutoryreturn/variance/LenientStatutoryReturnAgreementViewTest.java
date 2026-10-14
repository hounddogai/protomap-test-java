package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("code-812", "name-890");
        LenientStatutoryReturnAgreementView view = LenientStatutoryReturnAgreementViews.toLenientStatutoryReturnAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientStatutoryReturnAgreementViews.toLenientStatutoryReturnAgreementViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
